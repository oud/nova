package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Dossier;
import com.mycompany.nova.repository.rowmapper.DossierRowMapper;
import com.mycompany.nova.repository.rowmapper.PersonneRowMapper;
import com.mycompany.nova.repository.rowmapper.VerificationRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the Dossier entity.
 */
@SuppressWarnings("unused")
class DossierRepositoryInternalImpl extends SimpleR2dbcRepository<Dossier, Long> implements DossierRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final VerificationRowMapper verificationMapper;
    private final PersonneRowMapper personneMapper;
    private final DossierRowMapper dossierMapper;

    private static final Table entityTable = Table.aliased("dossier", EntityManager.ENTITY_ALIAS);
    private static final Table verificationTable = Table.aliased("verification", "verification");
    private static final Table debiteurTable = Table.aliased("personne", "debiteur");
    private static final Table creancierTable = Table.aliased("personne", "creancier");

    public DossierRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        VerificationRowMapper verificationMapper,
        PersonneRowMapper personneMapper,
        DossierRowMapper dossierMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(Dossier.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.verificationMapper = verificationMapper;
        this.personneMapper = personneMapper;
        this.dossierMapper = dossierMapper;
    }

    @Override
    public Flux<Dossier> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<Dossier> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = DossierSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(VerificationSqlHelper.getColumns(verificationTable, "verification"));
        columns.addAll(PersonneSqlHelper.getColumns(debiteurTable, "debiteur"));
        columns.addAll(PersonneSqlHelper.getColumns(creancierTable, "creancier"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(verificationTable)
            .on(Column.create("verification_id", entityTable))
            .equals(Column.create("id", verificationTable))
            .leftOuterJoin(debiteurTable)
            .on(Column.create("debiteur_id", entityTable))
            .equals(Column.create("id", debiteurTable))
            .leftOuterJoin(creancierTable)
            .on(Column.create("creancier_id", entityTable))
            .equals(Column.create("id", creancierTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, Dossier.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<Dossier> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<Dossier> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private Dossier process(Row row, RowMetadata metadata) {
        Dossier entity = dossierMapper.apply(row, "e");
        entity.setVerification(verificationMapper.apply(row, "verification"));
        entity.setDebiteur(personneMapper.apply(row, "debiteur"));
        entity.setCreancier(personneMapper.apply(row, "creancier"));
        return entity;
    }

    @Override
    public <S extends Dossier> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
