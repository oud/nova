package com.mycompany.nova.service;

import com.mycompany.nova.service.dto.InfosBancairesHistoDTO;
import org.springframework.data.domain.Pageable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Interface for managing {@link com.mycompany.nova.domain.InfosBancairesHisto}.
 */
public interface InfosBancairesHistoService {
    /**
     * Save a infosBancairesHisto.
     *
     * @param infosBancairesHistoDTO the entity to save.
     * @return the persisted entity.
     */
    Mono<InfosBancairesHistoDTO> save(InfosBancairesHistoDTO infosBancairesHistoDTO);

    /**
     * Updates a infosBancairesHisto.
     *
     * @param infosBancairesHistoDTO the entity to update.
     * @return the persisted entity.
     */
    Mono<InfosBancairesHistoDTO> update(InfosBancairesHistoDTO infosBancairesHistoDTO);

    /**
     * Partially updates a infosBancairesHisto.
     *
     * @param infosBancairesHistoDTO the entity to update partially.
     * @return the persisted entity.
     */
    Mono<InfosBancairesHistoDTO> partialUpdate(InfosBancairesHistoDTO infosBancairesHistoDTO);

    /**
     * Get all the infosBancairesHistos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Flux<InfosBancairesHistoDTO> findAll(Pageable pageable);

    /**
     * Returns the number of infosBancairesHistos available.
     * @return the number of entities in the database.
     *
     */
    Mono<Long> countAll();

    /**
     * Get the "id" infosBancairesHisto.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Mono<InfosBancairesHistoDTO> findOne(Long id);

    /**
     * Delete the "id" infosBancairesHisto.
     *
     * @param id the id of the entity.
     * @return a Mono to signal the deletion
     */
    Mono<Void> delete(Long id);
}
