package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Procedure;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the Procedure entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ProcedureRepository extends ReactiveCrudRepository<Procedure, Long>, ProcedureRepositoryInternal {
    Flux<Procedure> findAllBy(Pageable pageable);

    @Query("SELECT * FROM procedure entity WHERE entity.dossier_id = :id")
    Flux<Procedure> findByDossier(Long id);

    @Query("SELECT * FROM procedure entity WHERE entity.dossier_id IS NULL")
    Flux<Procedure> findAllWhereDossierIsNull();

    @Override
    <S extends Procedure> Mono<S> save(S entity);

    @Override
    Flux<Procedure> findAll();

    @Override
    Mono<Procedure> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface ProcedureRepositoryInternal {
    <S extends Procedure> Mono<S> save(S entity);

    Flux<Procedure> findAllBy(Pageable pageable);

    Flux<Procedure> findAll();

    Mono<Procedure> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<Procedure> findAllBy(Pageable pageable, Criteria criteria);
}
