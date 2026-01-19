package com.mycompany.nova.repository;

import com.mycompany.nova.domain.MoisSolvabilite;
import com.mycompany.nova.repository.rowmapper.EtudeSolvabiliteRowMapper;
import com.mycompany.nova.repository.rowmapper.MoisSolvabiliteRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the MoisSolvabilite entity.
 */
@SuppressWarnings("unused")
class MoisSolvabiliteRepositoryInternalImpl
    extends SimpleR2dbcRepository<MoisSolvabilite, Long>
    implements MoisSolvabiliteRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final EtudeSolvabiliteRowMapper etudesolvabiliteMapper;
    private final MoisSolvabiliteRowMapper moissolvabiliteMapper;

    private static final Table entityTable = Table.aliased("mois_solvabilite", EntityManager.ENTITY_ALIAS);
    private static final Table etudeSolvabiliteTable = Table.aliased("etude_solvabilite", "etudeSolvabilite");

    public MoisSolvabiliteRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        EtudeSolvabiliteRowMapper etudesolvabiliteMapper,
        MoisSolvabiliteRowMapper moissolvabiliteMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(MoisSolvabilite.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.etudesolvabiliteMapper = etudesolvabiliteMapper;
        this.moissolvabiliteMapper = moissolvabiliteMapper;
    }

    @Override
    public Flux<MoisSolvabilite> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<MoisSolvabilite> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = MoisSolvabiliteSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(EtudeSolvabiliteSqlHelper.getColumns(etudeSolvabiliteTable, "etudeSolvabilite"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(etudeSolvabiliteTable)
            .on(Column.create("etude_solvabilite_id", entityTable))
            .equals(Column.create("id", etudeSolvabiliteTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, MoisSolvabilite.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<MoisSolvabilite> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<MoisSolvabilite> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private MoisSolvabilite process(Row row, RowMetadata metadata) {
        MoisSolvabilite entity = moissolvabiliteMapper.apply(row, "e");
        entity.setEtudeSolvabilite(etudesolvabiliteMapper.apply(row, "etudeSolvabilite"));
        return entity;
    }

    @Override
    public <S extends MoisSolvabilite> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
