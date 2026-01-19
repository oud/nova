package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Beneficiaire;
import com.mycompany.nova.repository.rowmapper.BeneficiaireRowMapper;
import com.mycompany.nova.repository.rowmapper.PersonneRowMapper;
import com.mycompany.nova.repository.rowmapper.TitreExecutoireRowMapper;
import io.r2dbc.spi.Row;
import io.r2dbc.spi.RowMetadata;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.convert.R2dbcConverter;
import org.springframework.data.r2dbc.core.R2dbcEntityOperations;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.r2dbc.repository.support.SimpleR2dbcRepository;
import org.springframework.data.relational.core.sql.Column;
import org.springframework.data.relational.core.sql.Comparison;
import org.springframework.data.relational.core.sql.Condition;
import org.springframework.data.relational.core.sql.Conditions;
import org.springframework.data.relational.core.sql.Expression;
import org.springframework.data.relational.core.sql.Select;
import org.springframework.data.relational.core.sql.SelectBuilder.SelectFromAndJoinCondition;
import org.springframework.data.relational.core.sql.Table;
import org.springframework.data.relational.repository.support.MappingRelationalEntityInformation;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.r2dbc.core.RowsFetchSpec;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC custom repository implementation for the Beneficiaire entity.
 */
@SuppressWarnings("unused")
class BeneficiaireRepositoryInternalImpl extends SimpleR2dbcRepository<Beneficiaire, Long> implements BeneficiaireRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final TitreExecutoireRowMapper titreexecutoireMapper;
    private final PersonneRowMapper personneMapper;
    private final BeneficiaireRowMapper beneficiaireMapper;

    private static final Table entityTable = Table.aliased("beneficiaire", EntityManager.ENTITY_ALIAS);
    private static final Table titreExecutoireTable = Table.aliased("titre_executoire", "titreExecutoire");
    private static final Table personneTable = Table.aliased("personne", "personne");

    public BeneficiaireRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        TitreExecutoireRowMapper titreexecutoireMapper,
        PersonneRowMapper personneMapper,
        BeneficiaireRowMapper beneficiaireMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(Beneficiaire.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.titreexecutoireMapper = titreexecutoireMapper;
        this.personneMapper = personneMapper;
        this.beneficiaireMapper = beneficiaireMapper;
    }

    @Override
    public Flux<Beneficiaire> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<Beneficiaire> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = BeneficiaireSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(TitreExecutoireSqlHelper.getColumns(titreExecutoireTable, "titreExecutoire"));
        columns.addAll(PersonneSqlHelper.getColumns(personneTable, "personne"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(titreExecutoireTable)
            .on(Column.create("titre_executoire_id", entityTable))
            .equals(Column.create("id", titreExecutoireTable))
            .leftOuterJoin(personneTable)
            .on(Column.create("personne_id", entityTable))
            .equals(Column.create("id", personneTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, Beneficiaire.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<Beneficiaire> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<Beneficiaire> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private Beneficiaire process(Row row, RowMetadata metadata) {
        Beneficiaire entity = beneficiaireMapper.apply(row, "e");
        entity.setTitreExecutoire(titreexecutoireMapper.apply(row, "titreExecutoire"));
        entity.setPersonne(personneMapper.apply(row, "personne"));
        return entity;
    }

    @Override
    public <S extends Beneficiaire> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
