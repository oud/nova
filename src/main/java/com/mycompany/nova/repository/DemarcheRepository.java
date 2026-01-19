package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Demarche;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the Demarche entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DemarcheRepository extends ReactiveCrudRepository<Demarche, Long>, DemarcheRepositoryInternal {
    Flux<Demarche> findAllBy(Pageable pageable);

    @Query("SELECT * FROM demarche entity WHERE entity.dossier_id = :id")
    Flux<Demarche> findByDossier(Long id);

    @Query("SELECT * FROM demarche entity WHERE entity.dossier_id IS NULL")
    Flux<Demarche> findAllWhereDossierIsNull();

    @Override
    <S extends Demarche> Mono<S> save(S entity);

    @Override
    Flux<Demarche> findAll();

    @Override
    Mono<Demarche> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface DemarcheRepositoryInternal {
    <S extends Demarche> Mono<S> save(S entity);

    Flux<Demarche> findAllBy(Pageable pageable);

    Flux<Demarche> findAll();

    Mono<Demarche> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<Demarche> findAllBy(Pageable pageable, Criteria criteria);
}
