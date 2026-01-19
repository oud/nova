package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.StatutDossierDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.StatutDossier}.
 */
public interface StatutDossierService {
    /**
     * Save a statutDossier.
     *
     * @param statutDossierDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<StatutDossierDTO> save(StatutDossierDTO statutDossierDTO);

    /**
     * Updates a statutDossier.
     *
     * @param statutDossierDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<StatutDossierDTO> update(StatutDossierDTO statutDossierDTO);

    /**
     * Partially updates a statutDossier.
     *
     * @param statutDossierDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<StatutDossierDTO> partialUpdate(StatutDossierDTO statutDossierDTO);

    /**
     * Get all the statutDossiers.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<StatutDossierDTO> findAll(Pageable pageable);

    /**
     * Returns the number of statutDossiers available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" statutDossier.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<StatutDossierDTO> findOne(Long id);

    /**
     * Delete the "id" statutDossier.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
