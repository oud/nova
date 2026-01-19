package com.mycompany.nova.repository;

import com.mycompany.nova.domain.ModePaiement;
import com.mycompany.nova.repository.rowmapper.DossierRowMapper;
import com.mycompany.nova.repository.rowmapper.ModePaiementRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the ModePaiement entity.
 */
@SuppressWarnings("unused")
class ModePaiementRepositoryInternalImpl extends SimpleR2dbcRepository<ModePaiement, Long> implements ModePaiementRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final DossierRowMapper dossierMapper;
    private final ProcedureRowMapper procedureMapper;
    private final ModePaiementRowMapper modepaiementMapper;

    private static final Table entityTable = Table.aliased("mode_paiement", EntityManager.ENTITY_ALIAS);
    private static final Table dossierTable = Table.aliased("dossier", "dossier");
    private static final Table procedureTable = Table.aliased("procedure", "e_procedure");

    public ModePaiementRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        DossierRowMapper dossierMapper,
        ProcedureRowMapper procedureMapper,
        ModePaiementRowMapper modepaiementMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(ModePaiement.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.dossierMapper = dossierMapper;
        this.procedureMapper = procedureMapper;
        this.modepaiementMapper = modepaiementMapper;
    }

    @Override
    public Flux<ModePaiement> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<ModePaiement> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = ModePaiementSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(DossierSqlHelper.getColumns(dossierTable, "dossier"));
        columns.addAll(ProcedureSqlHelper.getColumns(procedureTable, "procedure"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(dossierTable)
            .on(Column.create("dossier_id", entityTable))
            .equals(Column.create("id", dossierTable))
            .leftOuterJoin(procedureTable)
            .on(Column.create("procedure_id", entityTable))
            .equals(Column.create("id", procedureTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, ModePaiement.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<ModePaiement> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<ModePaiement> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private ModePaiement process(Row row, RowMetadata metadata) {
        ModePaiement entity = modepaiementMapper.apply(row, "e");
        entity.setDossier(dossierMapper.apply(row, "dossier"));
        entity.setProcedure(procedureMapper.apply(row, "procedure"));
        return entity;
    }

    @Override
    public <S extends ModePaiement> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
