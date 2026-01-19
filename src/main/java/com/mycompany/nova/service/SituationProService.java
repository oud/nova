package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.SituationProDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.SituationPro}.
 */
public interface SituationProService {
    /**
     * Save a situationPro.
     *
     * @param situationProDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<SituationProDTO> save(SituationProDTO situationProDTO);

    /**
     * Updates a situationPro.
     *
     * @param situationProDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<SituationProDTO> update(SituationProDTO situationProDTO);

    /**
     * Partially updates a situationPro.
     *
     * @param situationProDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<SituationProDTO> partialUpdate(SituationProDTO situationProDTO);

    /**
     * Get all the situationPros.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<SituationProDTO> findAll(Pageable pageable);

    /**
     * Returns the number of situationPros available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" situationPro.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<SituationProDTO> findOne(Long id);

    /**
     * Delete the "id" situationPro.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
