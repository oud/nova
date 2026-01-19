package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.EcheancierMoisDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.EcheancierMois}.
 */
public interface EcheancierMoisService {
    /**
     * Save a echeancierMois.
     *
     * @param echeancierMoisDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<EcheancierMoisDTO> save(EcheancierMoisDTO echeancierMoisDTO);

    /**
     * Updates a echeancierMois.
     *
     * @param echeancierMoisDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<EcheancierMoisDTO> update(EcheancierMoisDTO echeancierMoisDTO);

    /**
     * Partially updates a echeancierMois.
     *
     * @param echeancierMoisDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<EcheancierMoisDTO> partialUpdate(EcheancierMoisDTO echeancierMoisDTO);

    /**
     * Get all the echeancierMois.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<EcheancierMoisDTO> findAll(Pageable pageable);

    /**
     * Returns the number of echeancierMois available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" echeancierMois.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<EcheancierMoisDTO> findOne(Long id);

    /**
     * Delete the "id" echeancierMois.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
