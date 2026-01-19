package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.EtudeSolvabiliteRepository;
import com.mycompany.nova.service.EtudeSolvabiliteService;
import com.mycompany.nova.service.dto.EtudeSolvabiliteDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.EtudeSolvabilite}.
 */
@RestController
@RequestMapping("/api/etude-solvabilites")
public class EtudeSolvabiliteResource {

    private static final Logger LOG = LoggerFactory.getLogger(EtudeSolvabiliteResource.class);

    private static final String ENTITY_NAME = "etudeSolvabilite";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final EtudeSolvabiliteService etudeSolvabiliteService;

    private final EtudeSolvabiliteRepository etudeSolvabiliteRepository;

    public EtudeSolvabiliteResource(
        EtudeSolvabiliteService etudeSolvabiliteService,
        EtudeSolvabiliteRepository etudeSolvabiliteRepository
    ) {
        this.etudeSolvabiliteService = etudeSolvabiliteService;
        this.etudeSolvabiliteRepository = etudeSolvabiliteRepository;
    }

    /**
     * {@code POST  /etude-solvabilites} : Create a new etudeSolvabilite.
     *
     * @param etudeSolvabiliteDTO the etudeSolvabiliteDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new etudeSolvabiliteDTO, or with status {@code 400 (Bad Request)} if the etudeSolvabilite has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<EtudeSolvabiliteDTO>> createEtudeSolvabilite(@RequestBody EtudeSolvabiliteDTO etudeSolvabiliteDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save EtudeSolvabilite : {}", etudeSolvabiliteDTO);
        if (etudeSolvabiliteDTO.getId() != null) {
            throw new BadRequestAlertException("A new etudeSolvabilite cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return etudeSolvabiliteService
            .save(etudeSolvabiliteDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/etude-solvabilites/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /etude-solvabilites/:id} : Updates an existing etudeSolvabilite.
     *
     * @param id the id of the etudeSolvabiliteDTO to save.
     * @param etudeSolvabiliteDTO the etudeSolvabiliteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated etudeSolvabiliteDTO,
     * or with status {@code 400 (Bad Request)} if the etudeSolvabiliteDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the etudeSolvabiliteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<EtudeSolvabiliteDTO>> updateEtudeSolvabilite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EtudeSolvabiliteDTO etudeSolvabiliteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EtudeSolvabilite : {}, {}", id, etudeSolvabiliteDTO);
        if (etudeSolvabiliteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, etudeSolvabiliteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return etudeSolvabiliteRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return etudeSolvabiliteService
                    .update(etudeSolvabiliteDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /etude-solvabilites/:id} : Partial updates given fields of an existing etudeSolvabilite, field will ignore if it is null
     *
     * @param id the id of the etudeSolvabiliteDTO to save.
     * @param etudeSolvabiliteDTO the etudeSolvabiliteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated etudeSolvabiliteDTO,
     * or with status {@code 400 (Bad Request)} if the etudeSolvabiliteDTO is not valid,
     * or with status {@code 404 (Not Found)} if the etudeSolvabiliteDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the etudeSolvabiliteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<EtudeSolvabiliteDTO>> partialUpdateEtudeSolvabilite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EtudeSolvabiliteDTO etudeSolvabiliteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update EtudeSolvabilite partially : {}, {}", id, etudeSolvabiliteDTO);
        if (etudeSolvabiliteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, etudeSolvabiliteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return etudeSolvabiliteRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<EtudeSolvabiliteDTO> result = etudeSolvabiliteService.partialUpdate(etudeSolvabiliteDTO);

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
     * {@code GET  /etude-solvabilites} : get all the etudeSolvabilites.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of etudeSolvabilites in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<EtudeSolvabiliteDTO>>> getAllEtudeSolvabilites(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of EtudeSolvabilites");
        return etudeSolvabiliteService
            .countAll()
            .zipWith(etudeSolvabiliteService.findAll(pageable).collectList())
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
     * {@code GET  /etude-solvabilites/:id} : get the "id" etudeSolvabilite.
     *
     * @param id the id of the etudeSolvabiliteDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the etudeSolvabiliteDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<EtudeSolvabiliteDTO>> getEtudeSolvabilite(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EtudeSolvabilite : {}", id);
        Mono<EtudeSolvabiliteDTO> etudeSolvabiliteDTO = etudeSolvabiliteService.findOne(id);
        return ResponseUtil.wrapOrNotFound(etudeSolvabiliteDTO);
    }

    /**
     * {@code DELETE  /etude-solvabilites/:id} : delete the "id" etudeSolvabilite.
     *
     * @param id the id of the etudeSolvabiliteDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteEtudeSolvabilite(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EtudeSolvabilite : {}", id);
        return etudeSolvabiliteService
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
