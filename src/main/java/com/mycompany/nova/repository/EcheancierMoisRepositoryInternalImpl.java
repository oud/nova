package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EcheancierMois;
import com.mycompany.nova.repository.rowmapper.EcheancierMoisRowMapper;
import com.mycompany.nova.repository.rowmapper.EcheancierRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the EcheancierMois entity.
 */
@SuppressWarnings("unused")
class EcheancierMoisRepositoryInternalImpl extends SimpleR2dbcRepository<EcheancierMois, Long> implements EcheancierMoisRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final EcheancierRowMapper echeancierMapper;
    private final EcheancierMoisRowMapper echeanciermoisMapper;

    private static final Table entityTable = Table.aliased("echeancier_mois", EntityManager.ENTITY_ALIAS);
    private static final Table echeancierTable = Table.aliased("echeancier", "echeancier");

    public EcheancierMoisRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        EcheancierRowMapper echeancierMapper,
        EcheancierMoisRowMapper echeanciermoisMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(EcheancierMois.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.echeancierMapper = echeancierMapper;
        this.echeanciermoisMapper = echeanciermoisMapper;
    }

    @Override
    public Flux<EcheancierMois> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<EcheancierMois> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = EcheancierMoisSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(EcheancierSqlHelper.getColumns(echeancierTable, "echeancier"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(echeancierTable)
            .on(Column.create("echeancier_id", entityTable))
            .equals(Column.create("id", echeancierTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, EcheancierMois.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<EcheancierMois> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<EcheancierMois> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private EcheancierMois process(Row row, RowMetadata metadata) {
        EcheancierMois entity = echeanciermoisMapper.apply(row, "e");
        entity.setEcheancier(echeancierMapper.apply(row, "echeancier"));
        return entity;
    }

    @Override
    public <S extends EcheancierMois> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
