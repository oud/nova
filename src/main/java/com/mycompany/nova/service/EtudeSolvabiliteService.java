package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.EtudeSolvabiliteDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.EtudeSolvabilite}.
 */
public interface EtudeSolvabiliteService {
    /**
     * Save a etudeSolvabilite.
     *
     * @param etudeSolvabiliteDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<EtudeSolvabiliteDTO> save(EtudeSolvabiliteDTO etudeSolvabiliteDTO);

    /**
     * Updates a etudeSolvabilite.
     *
     * @param etudeSolvabiliteDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<EtudeSolvabiliteDTO> update(EtudeSolvabiliteDTO etudeSolvabiliteDTO);

    /**
     * Partially updates a etudeSolvabilite.
     *
     * @param etudeSolvabiliteDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<EtudeSolvabiliteDTO> partialUpdate(EtudeSolvabiliteDTO etudeSolvabiliteDTO);

    /**
     * Get all the etudeSolvabilites.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<EtudeSolvabiliteDTO> findAll(Pageable pageable);

    /**
     * Returns the number of etudeSolvabilites available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" etudeSolvabilite.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<EtudeSolvabiliteDTO> findOne(Long id);

    /**
     * Delete the "id" etudeSolvabilite.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
