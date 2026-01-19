package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.EtatDetteMoisDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.EtatDetteMois}.
 */
public interface EtatDetteMoisService {
    /**
     * Save a etatDetteMois.
     *
     * @param etatDetteMoisDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<EtatDetteMoisDTO> save(EtatDetteMoisDTO etatDetteMoisDTO);

    /**
     * Updates a etatDetteMois.
     *
     * @param etatDetteMoisDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<EtatDetteMoisDTO> update(EtatDetteMoisDTO etatDetteMoisDTO);

    /**
     * Partially updates a etatDetteMois.
     *
     * @param etatDetteMoisDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<EtatDetteMoisDTO> partialUpdate(EtatDetteMoisDTO etatDetteMoisDTO);

    /**
     * Get all the etatDetteMois.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<EtatDetteMoisDTO> findAll(Pageable pageable);

    /**
     * Returns the number of etatDetteMois available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" etatDetteMois.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<EtatDetteMoisDTO> findOne(Long id);

    /**
     * Delete the "id" etatDetteMois.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
