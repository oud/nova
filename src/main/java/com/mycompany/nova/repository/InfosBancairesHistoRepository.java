package com.mycompany.nova.repository;

import com.mycompany.nova.domain.InfosBancairesHisto;
import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the InfosBancairesHisto entity.
 */
@SuppressWarnings("unused")
@Repository
public interface InfosBancairesHistoRepository
    extends ReactiveCrudRepository<InfosBancairesHisto, Long>, InfosBancairesHistoRepositoryInternal {
    Flux<InfosBancairesHisto> findAllBy(Pageable pageable);

    @Query("SELECT * FROM infos_bancaires_histo entity WHERE entity.dossier_id = :id")
    Flux<InfosBancairesHisto> findByDossier(Long id);

    @Query("SELECT * FROM infos_bancaires_histo entity WHERE entity.dossier_id IS NULL")
    Flux<InfosBancairesHisto> findAllWhereDossierIsNull();

    @Query("SELECT * FROM infos_bancaires_histo entity WHERE entity.personne_id = :id")
    Flux<InfosBancairesHisto> findByPersonne(Long id);

    @Query("SELECT * FROM infos_bancaires_histo entity WHERE entity.personne_id IS NULL")
    Flux<InfosBancairesHisto> findAllWherePersonneIsNull();

    @Override
    <S extends InfosBancairesHisto> Mono<S> save(S entity);

    @Override
    Flux<InfosBancairesHisto> findAll();

    @Override
    Mono<InfosBancairesHisto> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface InfosBancairesHistoRepositoryInternal {
    <S extends InfosBancairesHisto> Mono<S> save(S entity);

    Flux<InfosBancairesHisto> findAllBy(Pageable pageable);

    Flux<InfosBancairesHisto> findAll();

    Mono<InfosBancairesHisto> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<InfosBancairesHisto> findAllBy(Pageable pageable, Criteria criteria);
}
