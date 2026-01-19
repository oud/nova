package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.VerificationDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.Verification}.
 */
public interface VerificationService {
    /**
     * Save a verification.
     *
     * @param verificationDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<VerificationDTO> save(VerificationDTO verificationDTO);

    /**
     * Updates a verification.
     *
     * @param verificationDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<VerificationDTO> update(VerificationDTO verificationDTO);

    /**
     * Partially updates a verification.
     *
     * @param verificationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<VerificationDTO> partialUpdate(VerificationDTO verificationDTO);

    /**
     * Get all the verifications.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<VerificationDTO> findAll(Pageable pageable);

    /**
     * Get all the VerificationDTO where Dossier is {@code null}.
     *
     * @return the {@link Flux} of entities.
     */
    Flux<VerificationDTO> findAllWhereDossierIsNull();

    /**
     * Returns the number of verifications available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" verification.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<VerificationDTO> findOne(Long id);

    /**
     * Delete the "id" verification.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
