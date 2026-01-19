package com.mycompany.nova.repository;

import com.mycompany.nova.domain.EcheancierMois;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the EcheancierMois entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EcheancierMoisRepository extends ReactiveCrudRepository<EcheancierMois, Long>, EcheancierMoisRepositoryInternal {
    Flux<EcheancierMois> findAllBy(Pageable pageable);

    @Query("SELECT * FROM echeancier_mois entity WHERE entity.echeancier_id = :id")
    Flux<EcheancierMois> findByEcheancier(Long id);

    @Query("SELECT * FROM echeancier_mois entity WHERE entity.echeancier_id IS NULL")
    Flux<EcheancierMois> findAllWhereEcheancierIsNull();

    @Override
    <S extends EcheancierMois> Mono<S> save(S entity);

    @Override
    Flux<EcheancierMois> findAll();

    @Override
    Mono<EcheancierMois> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface EcheancierMoisRepositoryInternal {
    <S extends EcheancierMois> Mono<S> save(S entity);

    Flux<EcheancierMois> findAllBy(Pageable pageable);

    Flux<EcheancierMois> findAll();

    Mono<EcheancierMois> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<EcheancierMois> findAllBy(Pageable pageable, Criteria criteria);
}
