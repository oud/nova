package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.DemarcheDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.Demarche}.
 */
public interface DemarcheService {
    /**
     * Save a demarche.
     *
     * @param demarcheDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<DemarcheDTO> save(DemarcheDTO demarcheDTO);

    /**
     * Updates a demarche.
     *
     * @param demarcheDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<DemarcheDTO> update(DemarcheDTO demarcheDTO);

    /**
     * Partially updates a demarche.
     *
     * @param demarcheDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<DemarcheDTO> partialUpdate(DemarcheDTO demarcheDTO);

    /**
     * Get all the demarches.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<DemarcheDTO> findAll(Pageable pageable);

    /**
     * Returns the number of demarches available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" demarche.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<DemarcheDTO> findOne(Long id);

    /**
     * Delete the "id" demarche.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
