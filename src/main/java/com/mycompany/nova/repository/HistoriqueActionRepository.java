package com.mycompany.nova.repository;

import com.mycompany.nova.domain.HistoriqueAction;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the HistoriqueAction entity.
 */
@SuppressWarnings("unused")
@Repository
public interface HistoriqueActionRepository extends ReactiveCrudRepository<HistoriqueAction, Long>, HistoriqueActionRepositoryInternal {
    Flux<HistoriqueAction> findAllBy(Pageable pageable);

    @Query("SELECT * FROM historique_action entity WHERE entity.dossier_id = :id")
    Flux<HistoriqueAction> findByDossier(Long id);

    @Query("SELECT * FROM historique_action entity WHERE entity.dossier_id IS NULL")
    Flux<HistoriqueAction> findAllWhereDossierIsNull();

    @Query("SELECT * FROM historique_action entity WHERE entity.demarche_id = :id")
    Flux<HistoriqueAction> findByDemarche(Long id);

    @Query("SELECT * FROM historique_action entity WHERE entity.demarche_id IS NULL")
    Flux<HistoriqueAction> findAllWhereDemarcheIsNull();

    @Override
    <S extends HistoriqueAction> Mono<S> save(S entity);

    @Override
    Flux<HistoriqueAction> findAll();

    @Override
    Mono<HistoriqueAction> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface HistoriqueActionRepositoryInternal {
    <S extends HistoriqueAction> Mono<S> save(S entity);

    Flux<HistoriqueAction> findAllBy(Pageable pageable);

    Flux<HistoriqueAction> findAll();

    Mono<HistoriqueAction> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<HistoriqueAction> findAllBy(Pageable pageable, Criteria criteria);
}
