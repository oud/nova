package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.TitreExecutoireDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.TitreExecutoire}.
 */
public interface TitreExecutoireService {
    /**
     * Save a titreExecutoire.
     *
     * @param titreExecutoireDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<TitreExecutoireDTO> save(TitreExecutoireDTO titreExecutoireDTO);

    /**
     * Updates a titreExecutoire.
     *
     * @param titreExecutoireDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<TitreExecutoireDTO> update(TitreExecutoireDTO titreExecutoireDTO);

    /**
     * Partially updates a titreExecutoire.
     *
     * @param titreExecutoireDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<TitreExecutoireDTO> partialUpdate(TitreExecutoireDTO titreExecutoireDTO);

    /**
     * Get all the titreExecutoires.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<TitreExecutoireDTO> findAll(Pageable pageable);

    /**
     * Returns the number of titreExecutoires available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" titreExecutoire.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<TitreExecutoireDTO> findOne(Long id);

    /**
     * Delete the "id" titreExecutoire.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
