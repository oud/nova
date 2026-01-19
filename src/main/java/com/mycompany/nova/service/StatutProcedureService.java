package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.StatutProcedureDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.StatutProcedure}.
 */
public interface StatutProcedureService {
    /**
     * Save a statutProcedure.
     *
     * @param statutProcedureDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<StatutProcedureDTO> save(StatutProcedureDTO statutProcedureDTO);

    /**
     * Updates a statutProcedure.
     *
     * @param statutProcedureDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<StatutProcedureDTO> update(StatutProcedureDTO statutProcedureDTO);

    /**
     * Partially updates a statutProcedure.
     *
     * @param statutProcedureDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<StatutProcedureDTO> partialUpdate(StatutProcedureDTO statutProcedureDTO);

    /**
     * Get all the statutProcedures.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<StatutProcedureDTO> findAll(Pageable pageable);

    /**
     * Returns the number of statutProcedures available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" statutProcedure.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<StatutProcedureDTO> findOne(Long id);

    /**
     * Delete the "id" statutProcedure.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
