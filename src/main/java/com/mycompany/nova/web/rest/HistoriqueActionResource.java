package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.HistoriqueActionRepository;
import com.mycompany.nova.service.HistoriqueActionService;
import com.mycompany.nova.service.dto.HistoriqueActionDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.HistoriqueAction}.
 */
@RestController
@RequestMapping("/api/historique-actions")
public class HistoriqueActionResource {

    private static final Logger LOG = LoggerFactory.getLogger(HistoriqueActionResource.class);

    private static final String ENTITY_NAME = "historiqueAction";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final HistoriqueActionService historiqueActionService;

    private final HistoriqueActionRepository historiqueActionRepository;

    public HistoriqueActionResource(
        HistoriqueActionService historiqueActionService,
        HistoriqueActionRepository historiqueActionRepository
    ) {
        this.historiqueActionService = historiqueActionService;
        this.historiqueActionRepository = historiqueActionRepository;
    }

    /**
     * {@code POST  /historique-actions} : Create a new historiqueAction.
     *
     * @param historiqueActionDTO the historiqueActionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new historiqueActionDTO, or with status {@code 400 (Bad Request)} if the historiqueAction has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<HistoriqueActionDTO>> createHistoriqueAction(@RequestBody HistoriqueActionDTO historiqueActionDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save HistoriqueAction : {}", historiqueActionDTO);
        if (historiqueActionDTO.getId() != null) {
            throw new BadRequestAlertException("A new historiqueAction cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return historiqueActionService
            .save(historiqueActionDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/historique-actions/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /historique-actions/:id} : Updates an existing historiqueAction.
     *
     * @param id the id of the historiqueActionDTO to save.
     * @param historiqueActionDTO the historiqueActionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated historiqueActionDTO,
     * or with status {@code 400 (Bad Request)} if the historiqueActionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the historiqueActionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<HistoriqueActionDTO>> updateHistoriqueAction(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody HistoriqueActionDTO historiqueActionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update HistoriqueAction : {}, {}", id, historiqueActionDTO);
        if (historiqueActionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, historiqueActionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return historiqueActionRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return historiqueActionService
                    .update(historiqueActionDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /historique-actions/:id} : Partial updates given fields of an existing historiqueAction, field will ignore if it is null
     *
     * @param id the id of the historiqueActionDTO to save.
     * @param historiqueActionDTO the historiqueActionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated historiqueActionDTO,
     * or with status {@code 400 (Bad Request)} if the historiqueActionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the historiqueActionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the historiqueActionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<HistoriqueActionDTO>> partialUpdateHistoriqueAction(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody HistoriqueActionDTO historiqueActionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update HistoriqueAction partially : {}, {}", id, historiqueActionDTO);
        if (historiqueActionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, historiqueActionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return historiqueActionRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<HistoriqueActionDTO> result = historiqueActionService.partialUpdate(historiqueActionDTO);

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
     * {@code GET  /historique-actions} : get all the historiqueActions.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of historiqueActions in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<HistoriqueActionDTO>>> getAllHistoriqueActions(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of HistoriqueActions");
        return historiqueActionService
            .countAll()
            .zipWith(historiqueActionService.findAll(pageable).collectList())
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
     * {@code GET  /historique-actions/:id} : get the "id" historiqueAction.
     *
     * @param id the id of the historiqueActionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the historiqueActionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<HistoriqueActionDTO>> getHistoriqueAction(@PathVariable("id") Long id) {
        LOG.debug("REST request to get HistoriqueAction : {}", id);
        Mono<HistoriqueActionDTO> historiqueActionDTO = historiqueActionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(historiqueActionDTO);
    }

    /**
     * {@code DELETE  /historique-actions/:id} : delete the "id" historiqueAction.
     *
     * @param id the id of the historiqueActionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteHistoriqueAction(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete HistoriqueAction : {}", id);
        return historiqueActionService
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
