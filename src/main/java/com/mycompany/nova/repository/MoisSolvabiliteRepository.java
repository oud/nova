package com.mycompany.nova.repository;

import com.mycompany.nova.domain.MoisSolvabilite;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the MoisSolvabilite entity.
 */
@SuppressWarnings("unused")
@Repository
public interface MoisSolvabiliteRepository extends ReactiveCrudRepository<MoisSolvabilite, Long>, MoisSolvabiliteRepositoryInternal {
    Flux<MoisSolvabilite> findAllBy(Pageable pageable);

    @Query("SELECT * FROM mois_solvabilite entity WHERE entity.etude_solvabilite_id = :id")
    Flux<MoisSolvabilite> findByEtudeSolvabilite(Long id);

    @Query("SELECT * FROM mois_solvabilite entity WHERE entity.etude_solvabilite_id IS NULL")
    Flux<MoisSolvabilite> findAllWhereEtudeSolvabiliteIsNull();

    @Override
    <S extends MoisSolvabilite> Mono<S> save(S entity);

    @Override
    Flux<MoisSolvabilite> findAll();

    @Override
    Mono<MoisSolvabilite> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface MoisSolvabiliteRepositoryInternal {
    <S extends MoisSolvabilite> Mono<S> save(S entity);

    Flux<MoisSolvabilite> findAllBy(Pageable pageable);

    Flux<MoisSolvabilite> findAll();

    Mono<MoisSolvabilite> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<MoisSolvabilite> findAllBy(Pageable pageable, Criteria criteria);
}
