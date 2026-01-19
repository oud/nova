package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EtatDetteCreance;
import com.mycompany.nova.repository.rowmapper.EcheancierRowMapper;
import com.mycompany.nova.repository.rowmapper.EtatDetteCreanceRowMapper;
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
 * Spring Data R2DBC custom repository implementation for the EtatDetteCreance entity.
 */
@SuppressWarnings("unused")
class EtatDetteCreanceRepositoryInternalImpl
    extends SimpleR2dbcRepository<EtatDetteCreance, Long>
    implements EtatDetteCreanceRepositoryInternal {

    private final DatabaseClient db;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;
    private final EntityManager entityManager;

    private final EcheancierRowMapper echeancierMapper;
    private final EtatDetteCreanceRowMapper etatdettecreanceMapper;

    private static final Table entityTable = Table.aliased("etat_dette_creance", EntityManager.ENTITY_ALIAS);
    private static final Table echeancierTable = Table.aliased("echeancier", "echeancier");

    public EtatDetteCreanceRepositoryInternalImpl(
        R2dbcEntityTemplate template,
        EntityManager entityManager,
        EcheancierRowMapper echeancierMapper,
        EtatDetteCreanceRowMapper etatdettecreanceMapper,
        R2dbcEntityOperations entityOperations,
        R2dbcConverter converter
    ) {
        super(
            new MappingRelationalEntityInformation(converter.getMappingContext().getRequiredPersistentEntity(EtatDetteCreance.class)),
            entityOperations,
            converter
        );
        this.db = template.getDatabaseClient();
        this.r2dbcEntityTemplate = template;
        this.entityManager = entityManager;
        this.echeancierMapper = echeancierMapper;
        this.etatdettecreanceMapper = etatdettecreanceMapper;
    }

    @Override
    public Flux<EtatDetteCreance> findAllBy(Pageable pageable) {
        return createQuery(pageable, null).all();
    }

    RowsFetchSpec<EtatDetteCreance> createQuery(Pageable pageable, Condition whereClause) {
        List<Expression> columns = EtatDetteCreanceSqlHelper.getColumns(entityTable, EntityManager.ENTITY_ALIAS);
        columns.addAll(EcheancierSqlHelper.getColumns(echeancierTable, "echeancier"));
        SelectFromAndJoinCondition selectFrom = Select.builder()
            .select(columns)
            .from(entityTable)
            .leftOuterJoin(echeancierTable)
            .on(Column.create("echeancier_id", entityTable))
            .equals(Column.create("id", echeancierTable));
        // we do not support Criteria here for now as of https://github.com/jhipster/generator-jhipster/issues/18269
        String select = entityManager.createSelect(selectFrom, EtatDetteCreance.class, pageable, whereClause);
        return db.sql(select).map(this::process);
    }

    @Override
    public Flux<EtatDetteCreance> findAll() {
        return findAllBy(null);
    }

    @Override
    public Mono<EtatDetteCreance> findById(Long id) {
        Comparison whereClause = Conditions.isEqual(entityTable.column("id"), Conditions.just(id.toString()));
        return createQuery(null, whereClause).one();
    }

    private EtatDetteCreance process(Row row, RowMetadata metadata) {
        EtatDetteCreance entity = etatdettecreanceMapper.apply(row, "e");
        entity.setEcheancier(echeancierMapper.apply(row, "echeancier"));
        return entity;
    }

    @Override
    public <S extends EtatDetteCreance> Mono<S> save(S entity) {
        return super.save(entity);
    }
}
