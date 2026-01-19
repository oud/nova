package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EtatDetteCreance;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the EtatDetteCreance entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EtatDetteCreanceRepository extends ReactiveCrudRepository<EtatDetteCreance, Long>, EtatDetteCreanceRepositoryInternal {
    Flux<EtatDetteCreance> findAllBy(Pageable pageable);

    @Query("SELECT * FROM etat_dette_creance entity WHERE entity.echeancier_id = :id")
    Flux<EtatDetteCreance> findByEcheancier(Long id);

    @Query("SELECT * FROM etat_dette_creance entity WHERE entity.echeancier_id IS NULL")
    Flux<EtatDetteCreance> findAllWhereEcheancierIsNull();

    @Override
    <S extends EtatDetteCreance> Mono<S> save(S entity);

    @Override
    Flux<EtatDetteCreance> findAll();

    @Override
    Mono<EtatDetteCreance> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface EtatDetteCreanceRepositoryInternal {
    <S extends EtatDetteCreance> Mono<S> save(S entity);

    Flux<EtatDetteCreance> findAllBy(Pageable pageable);

    Flux<EtatDetteCreance> findAll();

    Mono<EtatDetteCreance> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<EtatDetteCreance> findAllBy(Pageable pageable, Criteria criteria);
}
