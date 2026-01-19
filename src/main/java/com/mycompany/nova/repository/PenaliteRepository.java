package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Penalite;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the Penalite entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PenaliteRepository extends ReactiveCrudRepository<Penalite, Long>, PenaliteRepositoryInternal {
    Flux<Penalite> findAllBy(Pageable pageable);

    @Query("SELECT * FROM penalite entity WHERE entity.dossier_id = :id")
    Flux<Penalite> findByDossier(Long id);

    @Query("SELECT * FROM penalite entity WHERE entity.dossier_id IS NULL")
    Flux<Penalite> findAllWhereDossierIsNull();

    @Override
    <S extends Penalite> Mono<S> save(S entity);

    @Override
    Flux<Penalite> findAll();

    @Override
    Mono<Penalite> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface PenaliteRepositoryInternal {
    <S extends Penalite> Mono<S> save(S entity);

    Flux<Penalite> findAllBy(Pageable pageable);

    Flux<Penalite> findAll();

    Mono<Penalite> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<Penalite> findAllBy(Pageable pageable, Criteria criteria);
}
