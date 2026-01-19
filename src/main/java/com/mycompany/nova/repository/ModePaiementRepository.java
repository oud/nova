package com.mycompany.nova.repository;

import com.mycompany.nova.domain.ModePaiement;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the ModePaiement entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ModePaiementRepository extends ReactiveCrudRepository<ModePaiement, Long>, ModePaiementRepositoryInternal {
    Flux<ModePaiement> findAllBy(Pageable pageable);

    @Query("SELECT * FROM mode_paiement entity WHERE entity.dossier_id = :id")
    Flux<ModePaiement> findByDossier(Long id);

    @Query("SELECT * FROM mode_paiement entity WHERE entity.dossier_id IS NULL")
    Flux<ModePaiement> findAllWhereDossierIsNull();

    @Query("SELECT * FROM mode_paiement entity WHERE entity.procedure_id = :id")
    Flux<ModePaiement> findByProcedure(Long id);

    @Query("SELECT * FROM mode_paiement entity WHERE entity.procedure_id IS NULL")
    Flux<ModePaiement> findAllWhereProcedureIsNull();

    @Override
    <S extends ModePaiement> Mono<S> save(S entity);

    @Override
    Flux<ModePaiement> findAll();

    @Override
    Mono<ModePaiement> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface ModePaiementRepositoryInternal {
    <S extends ModePaiement> Mono<S> save(S entity);

    Flux<ModePaiement> findAllBy(Pageable pageable);

    Flux<ModePaiement> findAll();

    Mono<ModePaiement> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<ModePaiement> findAllBy(Pageable pageable, Criteria criteria);
}
