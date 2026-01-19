package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.CibleDossierJourRepository;
import com.mycompany.nova.service.CibleDossierJourService;
import com.mycompany.nova.service.dto.CibleDossierJourDTO;
import com.mycompany.nova.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.ForwardedHeaderUtils;
import reactor.core.publisher.Mono;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.reactive.ResponseUtil;

/**
 * REST controller for managing {@link com.mycompany.nova.domain.CibleDossierJour}.
 */
@RestController
@RequestMapping("/api/cible-dossier-jours")
public class CibleDossierJourResource {

    private static final Logger LOG = LoggerFactory.getLogger(CibleDossierJourResource.class);

    private static final String ENTITY_NAME = "cibleDossierJour";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final CibleDossierJourService cibleDossierJourService;

    private final CibleDossierJourRepository cibleDossierJourRepository;

    public CibleDossierJourResource(
        CibleDossierJourService cibleDossierJourService,
        CibleDossierJourRepository cibleDossierJourRepository
    ) {
        this.cibleDossierJourService = cibleDossierJourService;
        this.cibleDossierJourRepository = cibleDossierJourRepository;
    }

    /**
     * {@code POST  /cible-dossier-jours} : Create a new cibleDossierJour.
     *
     * @param cibleDossierJourDTO the cibleDossierJourDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new cibleDossierJourDTO, or with status {@code 400 (Bad Request)} if the cibleDossierJour has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<CibleDossierJourDTO>> createCibleDossierJour(@RequestBody CibleDossierJourDTO cibleDossierJourDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save CibleDossierJour : {}", cibleDossierJourDTO);
        if (cibleDossierJourDTO.getId() != null) {
            throw new BadRequestAlertException("A new cibleDossierJour cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return cibleDossierJourService
            .save(cibleDossierJourDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/cible-dossier-jours/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /cible-dossier-jours/:id} : Updates an existing cibleDossierJour.
     *
     * @param id the id of the cibleDossierJourDTO to save.
     * @param cibleDossierJourDTO the cibleDossierJourDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated cibleDossierJourDTO,
     * or with status {@code 400 (Bad Request)} if the cibleDossierJourDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the cibleDossierJourDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<CibleDossierJourDTO>> updateCibleDossierJour(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CibleDossierJourDTO cibleDossierJourDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update CibleDossierJour : {}, {}", id, cibleDossierJourDTO);
        if (cibleDossierJourDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cibleDossierJourDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return cibleDossierJourRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return cibleDossierJourService
                    .update(cibleDossierJourDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /cible-dossier-jours/:id} : Partial updates given fields of an existing cibleDossierJour, field will ignore if it is null
     *
     * @param id the id of the cibleDossierJourDTO to save.
     * @param cibleDossierJourDTO the cibleDossierJourDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated cibleDossierJourDTO,
     * or with status {@code 400 (Bad Request)} if the cibleDossierJourDTO is not valid,
     * or with status {@code 404 (Not Found)} if the cibleDossierJourDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the cibleDossierJourDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<CibleDossierJourDTO>> partialUpdateCibleDossierJour(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody CibleDossierJourDTO cibleDossierJourDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update CibleDossierJour partially : {}, {}", id, cibleDossierJourDTO);
        if (cibleDossierJourDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, cibleDossierJourDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return cibleDossierJourRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<CibleDossierJourDTO> result = cibleDossierJourService.partialUpdate(cibleDossierJourDTO);

                return result
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(res ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, res.getId().toString()))
                            .body(res)
                    );
            });
    }

    /**
     * {@code GET  /cible-dossier-jours} : get all the cibleDossierJours.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of cibleDossierJours in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<CibleDossierJourDTO>>> getAllCibleDossierJours(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of CibleDossierJours");
        return cibleDossierJourService
            .countAll()
            .zipWith(cibleDossierJourService.findAll(pageable).collectList())
            .map(countWithEntities ->
                ResponseEntity.ok()
                    .headers(
                        PaginationUtil.generatePaginationHttpHeaders(
                            ForwardedHeaderUtils.adaptFromForwardedHeaders(request.getURI(), request.getHeaders()),
                            new PageImpl<>(countWithEntities.getT2(), pageable, countWithEntities.getT1())
                        )
                    )
                    .body(countWithEntities.getT2())
            );
    }

    /**
     * {@code GET  /cible-dossier-jours/:id} : get the "id" cibleDossierJour.
     *
     * @param id the id of the cibleDossierJourDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the cibleDossierJourDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<CibleDossierJourDTO>> getCibleDossierJour(@PathVariable("id") Long id) {
        LOG.debug("REST request to get CibleDossierJour : {}", id);
        Mono<CibleDossierJourDTO> cibleDossierJourDTO = cibleDossierJourService.findOne(id);
        return ResponseUtil.wrapOrNotFound(cibleDossierJourDTO);
    }

    /**
     * {@code DELETE  /cible-dossier-jours/:id} : delete the "id" cibleDossierJour.
     *
     * @param id the id of the cibleDossierJourDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteCibleDossierJour(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete CibleDossierJour : {}", id);
        return cibleDossierJourService
            .delete(id)
            .then(
                Mono.just(
                    ResponseEntity.noContent()
                        .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
                        .build()
                )
            );
    }
}
