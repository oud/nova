package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Dossier;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the Dossier entity.
 */
@SuppressWarnings("unused")
@Repository
public interface DossierRepository extends ReactiveCrudRepository<Dossier, Long>, DossierRepositoryInternal {
    Flux<Dossier> findAllBy(Pageable pageable);

    @Query("SELECT * FROM dossier entity WHERE entity.verification_id = :id")
    Flux<Dossier> findByVerification(Long id);

    @Query("SELECT * FROM dossier entity WHERE entity.verification_id IS NULL")
    Flux<Dossier> findAllWhereVerificationIsNull();

    @Query("SELECT * FROM dossier entity WHERE entity.debiteur_id = :id")
    Flux<Dossier> findByDebiteur(Long id);

    @Query("SELECT * FROM dossier entity WHERE entity.debiteur_id IS NULL")
    Flux<Dossier> findAllWhereDebiteurIsNull();

    @Query("SELECT * FROM dossier entity WHERE entity.creancier_id = :id")
    Flux<Dossier> findByCreancier(Long id);

    @Query("SELECT * FROM dossier entity WHERE entity.creancier_id IS NULL")
    Flux<Dossier> findAllWhereCreancierIsNull();

    @Override
    <S extends Dossier> Mono<S> save(S entity);

    @Override
    Flux<Dossier> findAll();

    @Override
    Mono<Dossier> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface DossierRepositoryInternal {
    <S extends Dossier> Mono<S> save(S entity);

    Flux<Dossier> findAllBy(Pageable pageable);

    Flux<Dossier> findAll();

    Mono<Dossier> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<Dossier> findAllBy(Pageable pageable, Criteria criteria);
}
