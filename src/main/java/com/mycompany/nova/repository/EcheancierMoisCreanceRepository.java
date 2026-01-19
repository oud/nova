package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EcheancierMoisCreance;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the EcheancierMoisCreance entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EcheancierMoisCreanceRepository
    extends ReactiveCrudRepository<EcheancierMoisCreance, Long>, EcheancierMoisCreanceRepositoryInternal {
    Flux<EcheancierMoisCreance> findAllBy(Pageable pageable);

    @Query("SELECT * FROM echeancier_mois_creance entity WHERE entity.echeancier_mois_id = :id")
    Flux<EcheancierMoisCreance> findByEcheancierMois(Long id);

    @Query("SELECT * FROM echeancier_mois_creance entity WHERE entity.echeancier_mois_id IS NULL")
    Flux<EcheancierMoisCreance> findAllWhereEcheancierMoisIsNull();

    @Override
    <S extends EcheancierMoisCreance> Mono<S> save(S entity);

    @Override
    Flux<EcheancierMoisCreance> findAll();

    @Override
    Mono<EcheancierMoisCreance> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface EcheancierMoisCreanceRepositoryInternal {
    <S extends EcheancierMoisCreance> Mono<S> save(S entity);

    Flux<EcheancierMoisCreance> findAllBy(Pageable pageable);

    Flux<EcheancierMoisCreance> findAll();

    Mono<EcheancierMoisCreance> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<EcheancierMoisCreance> findAllBy(Pageable pageable, Criteria criteria);
}
