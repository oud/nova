package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.CibleDossierJourDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.CibleDossierJour}.
 */
public interface CibleDossierJourService {
    /**
     * Save a cibleDossierJour.
     *
     * @param cibleDossierJourDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<CibleDossierJourDTO> save(CibleDossierJourDTO cibleDossierJourDTO);

    /**
     * Updates a cibleDossierJour.
     *
     * @param cibleDossierJourDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<CibleDossierJourDTO> update(CibleDossierJourDTO cibleDossierJourDTO);

    /**
     * Partially updates a cibleDossierJour.
     *
     * @param cibleDossierJourDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<CibleDossierJourDTO> partialUpdate(CibleDossierJourDTO cibleDossierJourDTO);

    /**
     * Get all the cibleDossierJours.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<CibleDossierJourDTO> findAll(Pageable pageable);

    /**
     * Returns the number of cibleDossierJours available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" cibleDossierJour.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<CibleDossierJourDTO> findOne(Long id);

    /**
     * Delete the "id" cibleDossierJour.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
