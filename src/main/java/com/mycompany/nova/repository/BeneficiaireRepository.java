package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Beneficiaire;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the Beneficiaire entity.
 */
@SuppressWarnings("unused")
@Repository
public interface BeneficiaireRepository extends ReactiveCrudRepository<Beneficiaire, Long>, BeneficiaireRepositoryInternal {
    Flux<Beneficiaire> findAllBy(Pageable pageable);

    @Query("SELECT * FROM beneficiaire entity WHERE entity.titre_executoire_id = :id")
    Flux<Beneficiaire> findByTitreExecutoire(Long id);

    @Query("SELECT * FROM beneficiaire entity WHERE entity.titre_executoire_id IS NULL")
    Flux<Beneficiaire> findAllWhereTitreExecutoireIsNull();

    @Query("SELECT * FROM beneficiaire entity WHERE entity.personne_id = :id")
    Flux<Beneficiaire> findByPersonne(Long id);

    @Query("SELECT * FROM beneficiaire entity WHERE entity.personne_id IS NULL")
    Flux<Beneficiaire> findAllWherePersonneIsNull();

    @Override
    <S extends Beneficiaire> Mono<S> save(S entity);

    @Override
    Flux<Beneficiaire> findAll();

    @Override
    Mono<Beneficiaire> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface BeneficiaireRepositoryInternal {
    <S extends Beneficiaire> Mono<S> save(S entity);

    Flux<Beneficiaire> findAllBy(Pageable pageable);

    Flux<Beneficiaire> findAll();

    Mono<Beneficiaire> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<Beneficiaire> findAllBy(Pageable pageable, Criteria criteria);
}
