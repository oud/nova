package com.mycompany.nova.repository;

import com.mycompany.nova.domain.Personne;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Spring Data R2DBC repository for the Personne entity.
 */
@SuppressWarnings("unused")
@Repository
public interface PersonneRepository extends ReactiveCrudRepository<Personne, Long>, PersonneRepositoryInternal {
    Flux<Personne> findAllBy(Pageable pageable);

    @Override
    <S extends Personne> Mono<S> save(S entity);

    @Override
    Flux<Personne> findAll();

    @Override
    Mono<Personne> findById(Long id);

    @Override
    Mono<Void> deleteById(Long id);
}

interface PersonneRepositoryInternal {
    <S extends Personne> Mono<S> save(S entity);

    Flux<Personne> findAllBy(Pageable pageable);

    Flux<Personne> findAll();

    Mono<Personne> findById(Long id);
    // this is not supported at the moment because of https://github.com/jhipster/generator-jhipster/issues/18269
    // Flux<Personne> findAllBy(Pageable pageable, Criteria criteria);
}
