package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.ProcedureRepository;
import com.mycompany.nova.service.ProcedureService;
import com.mycompany.nova.service.dto.ProcedureDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.Procedure}.
 */
@RestController
@RequestMapping("/api/procedures")
public class ProcedureResource {

    private static final Logger LOG = LoggerFactory.getLogger(ProcedureResource.class);

    private static final String ENTITY_NAME = "procedure";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final ProcedureService procedureService;

    private final ProcedureRepository procedureRepository;

    public ProcedureResource(ProcedureService procedureService, ProcedureRepository procedureRepository) {
        this.procedureService = procedureService;
        this.procedureRepository = procedureRepository;
    }

    /**
     * {@code POST  /procedures} : Create a new procedure.
     *
     * @param procedureDTO the procedureDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new procedureDTO, or with status {@code 400 (Bad Request)} if the procedure has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<ProcedureDTO>> createProcedure(@RequestBody ProcedureDTO procedureDTO) throws URISyntaxException {
        LOG.debug("REST request to save Procedure : {}", procedureDTO);
        if (procedureDTO.getId() != null) {
            throw new BadRequestAlertException("A new procedure cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return procedureService
            .save(procedureDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/procedures/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /procedures/:id} : Updates an existing procedure.
     *
     * @param id the id of the procedureDTO to save.
     * @param procedureDTO the procedureDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated procedureDTO,
     * or with status {@code 400 (Bad Request)} if the procedureDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the procedureDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<ProcedureDTO>> updateProcedure(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcedureDTO procedureDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Procedure : {}, {}", id, procedureDTO);
        if (procedureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, procedureDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return procedureRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return procedureService
                    .update(procedureDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /procedures/:id} : Partial updates given fields of an existing procedure, field will ignore if it is null
     *
     * @param id the id of the procedureDTO to save.
     * @param procedureDTO the procedureDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated procedureDTO,
     * or with status {@code 400 (Bad Request)} if the procedureDTO is not valid,
     * or with status {@code 404 (Not Found)} if the procedureDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the procedureDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<ProcedureDTO>> partialUpdateProcedure(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ProcedureDTO procedureDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Procedure partially : {}, {}", id, procedureDTO);
        if (procedureDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, procedureDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return procedureRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<ProcedureDTO> result = procedureService.partialUpdate(procedureDTO);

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
     * {@code GET  /procedures} : get all the procedures.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of procedures in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<ProcedureDTO>>> getAllProcedures(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of Procedures");
        return procedureService
            .countAll()
            .zipWith(procedureService.findAll(pageable).collectList())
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
     * {@code GET  /procedures/:id} : get the "id" procedure.
     *
     * @param id the id of the procedureDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the procedureDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<ProcedureDTO>> getProcedure(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Procedure : {}", id);
        Mono<ProcedureDTO> procedureDTO = procedureService.findOne(id);
        return ResponseUtil.wrapOrNotFound(procedureDTO);
    }

    /**
     * {@code DELETE  /procedures/:id} : delete the "id" procedure.
     *
     * @param id the id of the procedureDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteProcedure(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Procedure : {}", id);
        return procedureService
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
