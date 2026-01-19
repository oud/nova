package com.mycompany.nova.repository;

import com.mycompany.nova.domain.StatutProcedure;
import com.mycompany.nova.repository.rowmapper.ProcedureRowMapper;
import com.mycompany.nova.repository.rowmapper.StatutProcedureRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the StatutProcedure entity.
 */
@SuppressWarnings("unused")
class StatutProcedureRepositoryInternalImpl
    extends SimpleR2dbcRepository<StatutProcedure, Long>
    implements StatutProcedureRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final ProcedureRowMapper procedureMapper;
    private final StatutProcedureRowMapper statutprocedureMapper;

    private static final Table entityTable = Table.aliased("statut_procedure", EntityManager.ENTITY_ALIAS);
    private static final Table procedureTable = Table.aliased("procedure", "e_procedure");

    public StatutProcedureRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        ProcedureRowMapper procedureMapper,
        StatutProcedureRowMapper statutprocedureMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(StatutProcedure.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.procedureMapper = procedureMapper;
        this.statutprocedureMapper = statutprocedureMapper;
    }

    @Override
    public Flux<StatutProcedure> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<StatutProcedure> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = StatutProcedureSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(ProcedureSqlHelper.getColumns(procedureTable, "procedure"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(procedureTable)
            .on(Column.create("procedure_id", entityTable))
            .equals(Column.create("id", procedureTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, StatutProcedure.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<StatutProcedure> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<StatutProcedure> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private StatutProcedure process(Row row, RowMetadata metadata) {
        StatutProcedure entity = statutprocedureMapper.apply(row, "e");
        entity.setProcedure(procedureMapper.apply(row, "procedure"));
        return entity;
    }

    @Override
    public <S extends StatutProcedure> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
