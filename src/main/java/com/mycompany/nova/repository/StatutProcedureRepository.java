package com.mycompany.nova.repository;

import com.mycompany.nova.domain.StatutProcedure;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the StatutProcedure entity.
 */
@SuppressWarnings("unused")
@Repository
public interface StatutProcedureRepository extends ReactiveCrudRepository<StatutProcedure, Long>, StatutProcedureRepositoryInternal {
    Flux<StatutProcedure> findAllBy(Pageable pageable);

    @Query("SELECT * FROM statut_procedure entity WHERE entity.procedure_id = :id")
    Flux<StatutProcedure> findByProcedure(Long id);

    @Query("SELECT * FROM statut_procedure entity WHERE entity.procedure_id IS NULL")
    Flux<StatutProcedure> findAllWhereProcedureIsNull();

    @Override
    <S extends StatutProcedure> Mono<S> save(S entity);

    @Override
    Flux<StatutProcedure> findAll();

    @Override
    Mono<StatutProcedure> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface StatutProcedureRepositoryInternal {
    <S extends StatutProcedure> Mono<S> save(S entity);

    Flux<StatutProcedure> findAllBy(Pageable pageable);

    Flux<StatutProcedure> findAll();

    Mono<StatutProcedure> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<StatutProcedure> findAllBy(Pageable pageable, Criteria criteria);
}
