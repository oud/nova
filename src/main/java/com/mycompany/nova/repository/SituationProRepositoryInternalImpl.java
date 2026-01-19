package com.mycompany.nova.repository;

import com.mycompany.nova.domain.SituationPro;
import com.mycompany.nova.repository.rowmapper.PersonneRowMapper;
import com.mycompany.nova.repository.rowmapper.SituationProRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the SituationPro entity.
 */
@SuppressWarnings("unused")
class SituationProRepositoryInternalImpl extends SimpleR2dbcRepository<SituationPro, Long> implements SituationProRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final PersonneRowMapper personneMapper;
    private final SituationProRowMapper situationproMapper;

    private static final Table entityTable = Table.aliased("situation_pro", EntityManager.ENTITY_ALIAS);
    private static final Table debiteurTable = Table.aliased("personne", "debiteur");

    public SituationProRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        PersonneRowMapper personneMapper,
        SituationProRowMapper situationproMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(SituationPro.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.personneMapper = personneMapper;
        this.situationproMapper = situationproMapper;
    }

    @Override
    public Flux<SituationPro> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<SituationPro> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = SituationProSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(PersonneSqlHelper.getColumns(debiteurTable, "debiteur"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(debiteurTable)
            .on(Column.create("debiteur_id", entityTable))
            .equals(Column.create("id", debiteurTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, SituationPro.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<SituationPro> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<SituationPro> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private SituationPro process(Row row, RowMetadata metadata) {
        SituationPro entity = situationproMapper.apply(row, "e");
        entity.setDebiteur(personneMapper.apply(row, "debiteur"));
        return entity;
    }

    @Override
    public <S extends SituationPro> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
