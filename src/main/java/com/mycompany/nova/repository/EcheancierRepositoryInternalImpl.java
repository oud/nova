package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Echeancier;
import com.mycompany.nova.repository.rowmapper.EcheancierRowMapper;
import com.mycompany.nova.repository.rowmapper.EtudeSolvabiliteRowMapper;
import com.mycompany.nova.repository.rowmapper.PenaliteRowMapper;
import com.mycompany.nova.repository.rowmapper.ProcedureRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the Echeancier entity.
 */
@SuppressWarnings("unused")
class EcheancierRepositoryInternalImpl extends SimpleR2dbcRepository<Echeancier, Long> implements EcheancierRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final PenaliteRowMapper penaliteMapper;
    private final EtudeSolvabiliteRowMapper etudesolvabiliteMapper;
    private final ProcedureRowMapper procedureMapper;
    private final EcheancierRowMapper echeancierMapper;

    private static final Table entityTable = Table.aliased("echeancier", EntityManager.ENTITY_ALIAS);
    private static final Table penaliteTable = Table.aliased("penalite", "penalite");
    private static final Table etudeTable = Table.aliased("etude_solvabilite", "etude");
    private static final Table procedureTable = Table.aliased("procedure", "e_procedure");

    public EcheancierRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        PenaliteRowMapper penaliteMapper,
        EtudeSolvabiliteRowMapper etudesolvabiliteMapper,
        ProcedureRowMapper procedureMapper,
        EcheancierRowMapper echeancierMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(Echeancier.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.penaliteMapper = penaliteMapper;
        this.etudesolvabiliteMapper = etudesolvabiliteMapper;
        this.procedureMapper = procedureMapper;
        this.echeancierMapper = echeancierMapper;
    }

    @Override
    public Flux<Echeancier> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<Echeancier> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = EcheancierSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(PenaliteSqlHelper.getColumns(penaliteTable, "penalite"));
        columns.addAll(EtudeSolvabiliteSqlHelper.getColumns(etudeTable, "etude"));
        columns.addAll(ProcedureSqlHelper.getColumns(procedureTable, "procedure"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(penaliteTable)
            .on(Column.create("penalite_id", entityTable))
            .equals(Column.create("id", penaliteTable))
            .leftOuterJoin(etudeTable)
            .on(Column.create("etude_id", entityTable))
            .equals(Column.create("id", etudeTable))
            .leftOuterJoin(procedureTable)
            .on(Column.create("procedure_id", entityTable))
            .equals(Column.create("id", procedureTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, Echeancier.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<Echeancier> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<Echeancier> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private Echeancier process(Row row, RowMetadata metadata) {
        Echeancier entity = echeancierMapper.apply(row, "e");
        entity.setPenalite(penaliteMapper.apply(row, "penalite"));
        entity.setEtude(etudesolvabiliteMapper.apply(row, "etude"));
        entity.setProcedure(procedureMapper.apply(row, "procedure"));
        return entity;
    }

    @Override
    public <S extends Echeancier> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
