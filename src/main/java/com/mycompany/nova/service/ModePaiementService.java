package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.ModePaiementDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.ModePaiement}.
 */
public interface ModePaiementService {
    /**
     * Save a modePaiement.
     *
     * @param modePaiementDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<ModePaiementDTO> save(ModePaiementDTO modePaiementDTO);

    /**
     * Updates a modePaiement.
     *
     * @param modePaiementDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<ModePaiementDTO> update(ModePaiementDTO modePaiementDTO);

    /**
     * Partially updates a modePaiement.
     *
     * @param modePaiementDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<ModePaiementDTO> partialUpdate(ModePaiementDTO modePaiementDTO);

    /**
     * Get all the modePaiements.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<ModePaiementDTO> findAll(Pageable pageable);

    /**
     * Returns the number of modePaiements available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" modePaiement.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<ModePaiementDTO> findOne(Long id);

    /**
     * Delete the "id" modePaiement.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
