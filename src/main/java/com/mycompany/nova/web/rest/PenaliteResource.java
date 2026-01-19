package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.PenaliteRepository;
import com.mycompany.nova.service.PenaliteService;
import com.mycompany.nova.service.dto.PenaliteDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.Penalite}.
 */
@RestController
@RequestMapping("/api/penalites")
public class PenaliteResource {

    private static final Logger LOG = LoggerFactory.getLogger(PenaliteResource.class);

    private static final String ENTITY_NAME = "penalite";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final PenaliteService penaliteService;

    private final PenaliteRepository penaliteRepository;

    public PenaliteResource(PenaliteService penaliteService, PenaliteRepository penaliteRepository) {
        this.penaliteService = penaliteService;
        this.penaliteRepository = penaliteRepository;
    }

    /**
     * {@code POST  /penalites} : Create a new penalite.
     *
     * @param penaliteDTO the penaliteDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new penaliteDTO, or with status {@code 400 (Bad Request)} if the penalite has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<PenaliteDTO>> createPenalite(@RequestBody PenaliteDTO penaliteDTO) throws URISyntaxException {
        LOG.debug("REST request to save Penalite : {}", penaliteDTO);
        if (penaliteDTO.getId() != null) {
            throw new BadRequestAlertException("A new penalite cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return penaliteService
            .save(penaliteDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/penalites/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /penalites/:id} : Updates an existing penalite.
     *
     * @param id the id of the penaliteDTO to save.
     * @param penaliteDTO the penaliteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated penaliteDTO,
     * or with status {@code 400 (Bad Request)} if the penaliteDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the penaliteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<PenaliteDTO>> updatePenalite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PenaliteDTO penaliteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Penalite : {}, {}", id, penaliteDTO);
        if (penaliteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, penaliteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return penaliteRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return penaliteService
                    .update(penaliteDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /penalites/:id} : Partial updates given fields of an existing penalite, field will ignore if it is null
     *
     * @param id the id of the penaliteDTO to save.
     * @param penaliteDTO the penaliteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated penaliteDTO,
     * or with status {@code 400 (Bad Request)} if the penaliteDTO is not valid,
     * or with status {@code 404 (Not Found)} if the penaliteDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the penaliteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<PenaliteDTO>> partialUpdatePenalite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody PenaliteDTO penaliteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Penalite partially : {}, {}", id, penaliteDTO);
        if (penaliteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, penaliteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return penaliteRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<PenaliteDTO> result = penaliteService.partialUpdate(penaliteDTO);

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
     * {@code GET  /penalites} : get all the penalites.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of penalites in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<PenaliteDTO>>> getAllPenalites(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of Penalites");
        return penaliteService
            .countAll()
            .zipWith(penaliteService.findAll(pageable).collectList())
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
     * {@code GET  /penalites/:id} : get the "id" penalite.
     *
     * @param id the id of the penaliteDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the penaliteDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<PenaliteDTO>> getPenalite(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Penalite : {}", id);
        Mono<PenaliteDTO> penaliteDTO = penaliteService.findOne(id);
        return ResponseUtil.wrapOrNotFound(penaliteDTO);
    }

    /**
     * {@code DELETE  /penalites/:id} : delete the "id" penalite.
     *
     * @param id the id of the penaliteDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deletePenalite(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Penalite : {}", id);
        return penaliteService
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
