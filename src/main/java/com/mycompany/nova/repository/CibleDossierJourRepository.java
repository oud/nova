package com.mycompany.nova.repository;

import com.mycompany.nova.domain.CibleDossierJour;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the CibleDossierJour entity.
 */
@SuppressWarnings("unused")
@Repository
public interface CibleDossierJourRepository extends ReactiveCrudRepository<CibleDossierJour, Long>, CibleDossierJourRepositoryInternal {
    Flux<CibleDossierJour> findAllBy(Pageable pageable);

    @Query("SELECT * FROM cible_dossier_jour entity WHERE entity.dossier_id = :id")
    Flux<CibleDossierJour> findByDossier(Long id);

    @Query("SELECT * FROM cible_dossier_jour entity WHERE entity.dossier_id IS NULL")
    Flux<CibleDossierJour> findAllWhereDossierIsNull();

    @Override
    <S extends CibleDossierJour> Mono<S> save(S entity);

    @Override
    Flux<CibleDossierJour> findAll();

    @Override
    Mono<CibleDossierJour> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface CibleDossierJourRepositoryInternal {
    <S extends CibleDossierJour> Mono<S> save(S entity);

    Flux<CibleDossierJour> findAllBy(Pageable pageable);

    Flux<CibleDossierJour> findAll();

    Mono<CibleDossierJour> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<CibleDossierJour> findAllBy(Pageable pageable, Criteria criteria);
}
