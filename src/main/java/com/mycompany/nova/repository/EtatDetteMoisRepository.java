package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EtatDetteMois;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the EtatDetteMois entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EtatDetteMoisRepository extends ReactiveCrudRepository<EtatDetteMois, Long>, EtatDetteMoisRepositoryInternal {
    Flux<EtatDetteMois> findAllBy(Pageable pageable);

    @Query("SELECT * FROM etat_dette_mois entity WHERE entity.echeancier_id = :id")
    Flux<EtatDetteMois> findByEcheancier(Long id);

    @Query("SELECT * FROM etat_dette_mois entity WHERE entity.echeancier_id IS NULL")
    Flux<EtatDetteMois> findAllWhereEcheancierIsNull();

    @Query("SELECT * FROM etat_dette_mois entity WHERE entity.dossier_id = :id")
    Flux<EtatDetteMois> findByDossier(Long id);

    @Query("SELECT * FROM etat_dette_mois entity WHERE entity.dossier_id IS NULL")
    Flux<EtatDetteMois> findAllWhereDossierIsNull();

    @Override
    <S extends EtatDetteMois> Mono<S> save(S entity);

    @Override
    Flux<EtatDetteMois> findAll();

    @Override
    Mono<EtatDetteMois> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface EtatDetteMoisRepositoryInternal {
    <S extends EtatDetteMois> Mono<S> save(S entity);

    Flux<EtatDetteMois> findAllBy(Pageable pageable);

    Flux<EtatDetteMois> findAll();

    Mono<EtatDetteMois> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<EtatDetteMois> findAllBy(Pageable pageable, Criteria criteria);
}
