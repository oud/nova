package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.PenaliteDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.Penalite}.
 */
public interface PenaliteService {
    /**
     * Save a penalite.
     *
     * @param penaliteDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<PenaliteDTO> save(PenaliteDTO penaliteDTO);

    /**
     * Updates a penalite.
     *
     * @param penaliteDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<PenaliteDTO> update(PenaliteDTO penaliteDTO);

    /**
     * Partially updates a penalite.
     *
     * @param penaliteDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<PenaliteDTO> partialUpdate(PenaliteDTO penaliteDTO);

    /**
     * Get all the penalites.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<PenaliteDTO> findAll(Pageable pageable);

    /**
     * Returns the number of penalites available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" penalite.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<PenaliteDTO> findOne(Long id);

    /**
     * Delete the "id" penalite.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
