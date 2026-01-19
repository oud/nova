package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.StatutDossierRepository;
import com.mycompany.nova.service.StatutDossierService;
import com.mycompany.nova.service.dto.StatutDossierDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.StatutDossier}.
 */
@RestController
@RequestMapping("/api/statut-dossiers")
public class StatutDossierResource {

    private static final Logger LOG = LoggerFactory.getLogger(StatutDossierResource.class);

    private static final String ENTITY_NAME = "statutDossier";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final StatutDossierService statutDossierService;

    private final StatutDossierRepository statutDossierRepository;

    public StatutDossierResource(StatutDossierService statutDossierService, StatutDossierRepository statutDossierRepository) {
        this.statutDossierService = statutDossierService;
        this.statutDossierRepository = statutDossierRepository;
    }

    /**
     * {@code POST  /statut-dossiers} : Create a new statutDossier.
     *
     * @param statutDossierDTO the statutDossierDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new statutDossierDTO, or with status {@code 400 (Bad Request)} if the statutDossier has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<StatutDossierDTO>> createStatutDossier(@RequestBody StatutDossierDTO statutDossierDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save StatutDossier : {}", statutDossierDTO);
        if (statutDossierDTO.getId() != null) {
            throw new BadRequestAlertException("A new statutDossier cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return statutDossierService
            .save(statutDossierDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/statut-dossiers/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /statut-dossiers/:id} : Updates an existing statutDossier.
     *
     * @param id the id of the statutDossierDTO to save.
     * @param statutDossierDTO the statutDossierDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated statutDossierDTO,
     * or with status {@code 400 (Bad Request)} if the statutDossierDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the statutDossierDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<StatutDossierDTO>> updateStatutDossier(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody StatutDossierDTO statutDossierDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update StatutDossier : {}, {}", id, statutDossierDTO);
        if (statutDossierDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, statutDossierDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return statutDossierRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return statutDossierService
                    .update(statutDossierDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /statut-dossiers/:id} : Partial updates given fields of an existing statutDossier, field will ignore if it is null
     *
     * @param id the id of the statutDossierDTO to save.
     * @param statutDossierDTO the statutDossierDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated statutDossierDTO,
     * or with status {@code 400 (Bad Request)} if the statutDossierDTO is not valid,
     * or with status {@code 404 (Not Found)} if the statutDossierDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the statutDossierDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<StatutDossierDTO>> partialUpdateStatutDossier(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody StatutDossierDTO statutDossierDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update StatutDossier partially : {}, {}", id, statutDossierDTO);
        if (statutDossierDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, statutDossierDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return statutDossierRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<StatutDossierDTO> result = statutDossierService.partialUpdate(statutDossierDTO);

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
     * {@code GET  /statut-dossiers} : get all the statutDossiers.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of statutDossiers in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<StatutDossierDTO>>> getAllStatutDossiers(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of StatutDossiers");
        return statutDossierService
            .countAll()
            .zipWith(statutDossierService.findAll(pageable).collectList())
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
     * {@code GET  /statut-dossiers/:id} : get the "id" statutDossier.
     *
     * @param id the id of the statutDossierDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the statutDossierDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<StatutDossierDTO>> getStatutDossier(@PathVariable("id") Long id) {
        LOG.debug("REST request to get StatutDossier : {}", id);
        Mono<StatutDossierDTO> statutDossierDTO = statutDossierService.findOne(id);
        return ResponseUtil.wrapOrNotFound(statutDossierDTO);
    }

    /**
     * {@code DELETE  /statut-dossiers/:id} : delete the "id" statutDossier.
     *
     * @param id the id of the statutDossierDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteStatutDossier(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete StatutDossier : {}", id);
        return statutDossierService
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
