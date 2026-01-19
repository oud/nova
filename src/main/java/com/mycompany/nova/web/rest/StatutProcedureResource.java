package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.StatutProcedureRepository;
import com.mycompany.nova.service.StatutProcedureService;
import com.mycompany.nova.service.dto.StatutProcedureDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.StatutProcedure}.
 */
@RestController
@RequestMapping("/api/statut-procedures")
public class StatutProcedureResource {

    private static final Logger LOG = LoggerFactory.getLogger(StatutProcedureResource.class);

    private static final String ENTITY_NAME = "statutProcedure";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final StatutProcedureService statutProcedureService;

    private final StatutProcedureRepository statutProcedureRepository;

    public StatutProcedureResource(StatutProcedureService statutProcedureService, StatutProcedureRepository statutProcedureRepository) {
        this.statutProcedureService = statutProcedureService;
        this.statutProcedureRepository = statutProcedureRepository;
    }

    /**
     * {@code POST  /statut-procedures} : Create a new statutProcedure.
     *
     * @param statutProcedureDTO the statutProcedureDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new statutProcedureDTO, or with status {@code 400 (Bad Request)} if the statutProcedure has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<StatutProcedureDTO>> createStatutProcedure(@RequestBody StatutProcedureDTO statutProcedureDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save StatutProcedure : {}", statutProcedureDTO);
        if (statutProcedureDTO.getId() != null) {
            throw new BadRequestAlertException("A new statutProcedure cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return statutProcedureService
            .save(statutProcedureDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/statut-procedures/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /statut-procedures/:id} : Updates an existing statutProcedure.
     *
     * @param id the id of the statutProcedureDTO to save.
     * @param statutProcedureDTO the statutProcedureDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated statutProcedureDTO,
     * or with status {@code 400 (Bad Request)} if the statutProcedureDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the statutProcedureDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<StatutProcedureDTO>> updateStatutProcedure(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody StatutProcedureDTO statutProcedureDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update StatutProcedure : {}, {}", id, statutProcedureDTO);
        if (statutProcedureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, statutProcedureDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return statutProcedureRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return statutProcedureService
                    .update(statutProcedureDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /statut-procedures/:id} : Partial updates given fields of an existing statutProcedure, field will ignore if it is null
     *
     * @param id the id of the statutProcedureDTO to save.
     * @param statutProcedureDTO the statutProcedureDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated statutProcedureDTO,
     * or with status {@code 400 (Bad Request)} if the statutProcedureDTO is not valid,
     * or with status {@code 404 (Not Found)} if the statutProcedureDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the statutProcedureDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<StatutProcedureDTO>> partialUpdateStatutProcedure(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody StatutProcedureDTO statutProcedureDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update StatutProcedure partially : {}, {}", id, statutProcedureDTO);
        if (statutProcedureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, statutProcedureDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return statutProcedureRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<StatutProcedureDTO> result = statutProcedureService.partialUpdate(statutProcedureDTO);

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
     * {@code GET  /statut-procedures} : get all the statutProcedures.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of statutProcedures in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<StatutProcedureDTO>>> getAllStatutProcedures(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of StatutProcedures");
        return statutProcedureService
            .countAll()
            .zipWith(statutProcedureService.findAll(pageable).collectList())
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
     * {@code GET  /statut-procedures/:id} : get the "id" statutProcedure.
     *
     * @param id the id of the statutProcedureDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the statutProcedureDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<StatutProcedureDTO>> getStatutProcedure(@PathVariable("id") Long id) {
        LOG.debug("REST request to get StatutProcedure : {}", id);
        Mono<StatutProcedureDTO> statutProcedureDTO = statutProcedureService.findOne(id);
        return ResponseUtil.wrapOrNotFound(statutProcedureDTO);
    }

    /**
     * {@code DELETE  /statut-procedures/:id} : delete the "id" statutProcedure.
     *
     * @param id the id of the statutProcedureDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteStatutProcedure(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete StatutProcedure : {}", id);
        return statutProcedureService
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
