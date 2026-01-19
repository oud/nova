package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EtudeSolvabilite;
import com.mycompany.nova.repository.rowmapper.DossierRowMapper;
import com.mycompany.nova.repository.rowmapper.EtudeSolvabiliteRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the EtudeSolvabilite entity.
 */
@SuppressWarnings("unused")
class EtudeSolvabiliteRepositoryInternalImpl
    extends SimpleR2dbcRepository<EtudeSolvabilite, Long>
    implements EtudeSolvabiliteRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final DossierRowMapper dossierMapper;
    private final EtudeSolvabiliteRowMapper etudesolvabiliteMapper;

    private static final Table entityTable = Table.aliased("etude_solvabilite", EntityManager.ENTITY_ALIAS);
    private static final Table dossierTable = Table.aliased("dossier", "dossier");

    public EtudeSolvabiliteRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        DossierRowMapper dossierMapper,
        EtudeSolvabiliteRowMapper etudesolvabiliteMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(EtudeSolvabilite.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.dossierMapper = dossierMapper;
        this.etudesolvabiliteMapper = etudesolvabiliteMapper;
    }

    @Override
    public Flux<EtudeSolvabilite> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<EtudeSolvabilite> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = EtudeSolvabiliteSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(DossierSqlHelper.getColumns(dossierTable, "dossier"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(dossierTable)
            .on(Column.create("dossier_id", entityTable))
            .equals(Column.create("id", dossierTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, EtudeSolvabilite.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<EtudeSolvabilite> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<EtudeSolvabilite> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private EtudeSolvabilite process(Row row, RowMetadata metadata) {
        EtudeSolvabilite entity = etudesolvabiliteMapper.apply(row, "e");
        entity.setDossier(dossierMapper.apply(row, "dossier"));
        return entity;
    }

    @Override
    public <S extends EtudeSolvabilite> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
