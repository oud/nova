package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Echeancier;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the Echeancier entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EcheancierRepository extends ReactiveCrudRepository<Echeancier, Long>, EcheancierRepositoryInternal {
    Flux<Echeancier> findAllBy(Pageable pageable);

    @Query("SELECT * FROM echeancier entity WHERE entity.penalite_id = :id")
    Flux<Echeancier> findByPenalite(Long id);

    @Query("SELECT * FROM echeancier entity WHERE entity.penalite_id IS NULL")
    Flux<Echeancier> findAllWherePenaliteIsNull();

    @Query("SELECT * FROM echeancier entity WHERE entity.etude_id = :id")
    Flux<Echeancier> findByEtude(Long id);

    @Query("SELECT * FROM echeancier entity WHERE entity.etude_id IS NULL")
    Flux<Echeancier> findAllWhereEtudeIsNull();

    @Query("SELECT * FROM echeancier entity WHERE entity.procedure_id = :id")
    Flux<Echeancier> findByProcedure(Long id);

    @Query("SELECT * FROM echeancier entity WHERE entity.procedure_id IS NULL")
    Flux<Echeancier> findAllWhereProcedureIsNull();

    @Override
    <S extends Echeancier> Mono<S> save(S entity);

    @Override
    Flux<Echeancier> findAll();

    @Override
    Mono<Echeancier> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface EcheancierRepositoryInternal {
    <S extends Echeancier> Mono<S> save(S entity);

    Flux<Echeancier> findAllBy(Pageable pageable);

    Flux<Echeancier> findAll();

    Mono<Echeancier> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<Echeancier> findAllBy(Pageable pageable, Criteria criteria);
}
