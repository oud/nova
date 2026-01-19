package com.mycompany.nova.repository;

import com.mycompany.nova.domain.TitreExecutoire;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the TitreExecutoire entity.
 */
@SuppressWarnings("unused")
@Repository
public interface TitreExecutoireRepository extends ReactiveCrudRepository<TitreExecutoire, Long>, TitreExecutoireRepositoryInternal {
    Flux<TitreExecutoire> findAllBy(Pageable pageable);

    @Query("SELECT * FROM titre_executoire entity WHERE entity.dossier_id = :id")
    Flux<TitreExecutoire> findByDossier(Long id);

    @Query("SELECT * FROM titre_executoire entity WHERE entity.dossier_id IS NULL")
    Flux<TitreExecutoire> findAllWhereDossierIsNull();

    @Override
    <S extends TitreExecutoire> Mono<S> save(S entity);

    @Override
    Flux<TitreExecutoire> findAll();

    @Override
    Mono<TitreExecutoire> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface TitreExecutoireRepositoryInternal {
    <S extends TitreExecutoire> Mono<S> save(S entity);

    Flux<TitreExecutoire> findAllBy(Pageable pageable);

    Flux<TitreExecutoire> findAll();

    Mono<TitreExecutoire> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<TitreExecutoire> findAllBy(Pageable pageable, Criteria criteria);
}
