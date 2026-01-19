package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.DemarcheRepository;
import com.mycompany.nova.service.DemarcheService;
import com.mycompany.nova.service.dto.DemarcheDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.Demarche}.
 */
@RestController
@RequestMapping("/api/demarches")
public class DemarcheResource {

    private static final Logger LOG = LoggerFactory.getLogger(DemarcheResource.class);

    private static final String ENTITY_NAME = "demarche";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final DemarcheService demarcheService;

    private final DemarcheRepository demarcheRepository;

    public DemarcheResource(DemarcheService demarcheService, DemarcheRepository demarcheRepository) {
        this.demarcheService = demarcheService;
        this.demarcheRepository = demarcheRepository;
    }

    /**
     * {@code POST  /demarches} : Create a new demarche.
     *
     * @param demarcheDTO the demarcheDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new demarcheDTO, or with status {@code 400 (Bad Request)} if the demarche has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<DemarcheDTO>> createDemarche(@RequestBody DemarcheDTO demarcheDTO) throws URISyntaxException {
        LOG.debug("REST request to save Demarche : {}", demarcheDTO);
        if (demarcheDTO.getId() != null) {
            throw new BadRequestAlertException("A new demarche cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return demarcheService
            .save(demarcheDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/demarches/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /demarches/:id} : Updates an existing demarche.
     *
     * @param id the id of the demarcheDTO to save.
     * @param demarcheDTO the demarcheDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated demarcheDTO,
     * or with status {@code 400 (Bad Request)} if the demarcheDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the demarcheDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<DemarcheDTO>> updateDemarche(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DemarcheDTO demarcheDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Demarche : {}, {}", id, demarcheDTO);
        if (demarcheDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, demarcheDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return demarcheRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return demarcheService
                    .update(demarcheDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /demarches/:id} : Partial updates given fields of an existing demarche, field will ignore if it is null
     *
     * @param id the id of the demarcheDTO to save.
     * @param demarcheDTO the demarcheDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated demarcheDTO,
     * or with status {@code 400 (Bad Request)} if the demarcheDTO is not valid,
     * or with status {@code 404 (Not Found)} if the demarcheDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the demarcheDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<DemarcheDTO>> partialUpdateDemarche(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody DemarcheDTO demarcheDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Demarche partially : {}, {}", id, demarcheDTO);
        if (demarcheDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, demarcheDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return demarcheRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<DemarcheDTO> result = demarcheService.partialUpdate(demarcheDTO);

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
     * {@code GET  /demarches} : get all the demarches.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of demarches in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<DemarcheDTO>>> getAllDemarches(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of Demarches");
        return demarcheService
            .countAll()
            .zipWith(demarcheService.findAll(pageable).collectList())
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
     * {@code GET  /demarches/:id} : get the "id" demarche.
     *
     * @param id the id of the demarcheDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the demarcheDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<DemarcheDTO>> getDemarche(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Demarche : {}", id);
        Mono<DemarcheDTO> demarcheDTO = demarcheService.findOne(id);
        return ResponseUtil.wrapOrNotFound(demarcheDTO);
    }

    /**
     * {@code DELETE  /demarches/:id} : delete the "id" demarche.
     *
     * @param id the id of the demarcheDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteDemarche(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Demarche : {}", id);
        return demarcheService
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
