package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EcheancierMoisCreance;
import com.mycompany.nova.repository.rowmapper.EcheancierMoisCreanceRowMapper;
import com.mycompany.nova.repository.rowmapper.EcheancierMoisRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the EcheancierMoisCreance entity.
 */
@SuppressWarnings("unused")
class EcheancierMoisCreanceRepositoryInternalImpl
    extends SimpleR2dbcRepository<EcheancierMoisCreance, Long>
    implements EcheancierMoisCreanceRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final EcheancierMoisRowMapper echeanciermoisMapper;
    private final EcheancierMoisCreanceRowMapper echeanciermoiscreanceMapper;

    private static final Table entityTable = Table.aliased("echeancier_mois_creance", EntityManager.ENTITY_ALIAS);
    private static final Table echeancierMoisTable = Table.aliased("echeancier_mois", "echeancierMois");

    public EcheancierMoisCreanceRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        EcheancierMoisRowMapper echeanciermoisMapper,
        EcheancierMoisCreanceRowMapper echeanciermoiscreanceMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(EcheancierMoisCreance.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.echeanciermoisMapper = echeanciermoisMapper;
        this.echeanciermoiscreanceMapper = echeanciermoiscreanceMapper;
    }

    @Override
    public Flux<EcheancierMoisCreance> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<EcheancierMoisCreance> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = EcheancierMoisCreanceSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(EcheancierMoisSqlHelper.getColumns(echeancierMoisTable, "echeancierMois"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(echeancierMoisTable)
            .on(Column.create("echeancier_mois_id", entityTable))
            .equals(Column.create("id", echeancierMoisTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, EcheancierMoisCreance.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<EcheancierMoisCreance> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<EcheancierMoisCreance> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private EcheancierMoisCreance process(Row row, RowMetadata metadata) {
        EcheancierMoisCreance entity = echeanciermoiscreanceMapper.apply(row, "e");
        entity.setEcheancierMois(echeanciermoisMapper.apply(row, "echeancierMois"));
        return entity;
    }

    @Override
    public <S extends EcheancierMoisCreance> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
