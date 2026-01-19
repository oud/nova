package com.mycompany.nova.repository;

import com.mycompany.nova.domain.StatutDossier;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the StatutDossier entity.
 */
@SuppressWarnings("unused")
@Repository
public interface StatutDossierRepository extends ReactiveCrudRepository<StatutDossier, Long>, StatutDossierRepositoryInternal {
    Flux<StatutDossier> findAllBy(Pageable pageable);

    @Query("SELECT * FROM statut_dossier entity WHERE entity.dossier_id = :id")
    Flux<StatutDossier> findByDossier(Long id);

    @Query("SELECT * FROM statut_dossier entity WHERE entity.dossier_id IS NULL")
    Flux<StatutDossier> findAllWhereDossierIsNull();

    @Override
    <S extends StatutDossier> Mono<S> save(S entity);

    @Override
    Flux<StatutDossier> findAll();

    @Override
    Mono<StatutDossier> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface StatutDossierRepositoryInternal {
    <S extends StatutDossier> Mono<S> save(S entity);

    Flux<StatutDossier> findAllBy(Pageable pageable);

    Flux<StatutDossier> findAll();

    Mono<StatutDossier> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<StatutDossier> findAllBy(Pageable pageable, Criteria criteria);
}
