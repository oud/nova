package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EtudeSolvabilite;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the EtudeSolvabilite entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EtudeSolvabiliteRepository extends ReactiveCrudRepository<EtudeSolvabilite, Long>, EtudeSolvabiliteRepositoryInternal {
    Flux<EtudeSolvabilite> findAllBy(Pageable pageable);

    @Query("SELECT * FROM etude_solvabilite entity WHERE entity.dossier_id = :id")
    Flux<EtudeSolvabilite> findByDossier(Long id);

    @Query("SELECT * FROM etude_solvabilite entity WHERE entity.dossier_id IS NULL")
    Flux<EtudeSolvabilite> findAllWhereDossierIsNull();

    @Override
    <S extends EtudeSolvabilite> Mono<S> save(S entity);

    @Override
    Flux<EtudeSolvabilite> findAll();

    @Override
    Mono<EtudeSolvabilite> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface EtudeSolvabiliteRepositoryInternal {
    <S extends EtudeSolvabilite> Mono<S> save(S entity);

    Flux<EtudeSolvabilite> findAllBy(Pageable pageable);

    Flux<EtudeSolvabilite> findAll();

    Mono<EtudeSolvabilite> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<EtudeSolvabilite> findAllBy(Pageable pageable, Criteria criteria);
}
