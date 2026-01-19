package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.EcheancierMoisRepository;
import com.mycompany.nova.service.EcheancierMoisService;
import com.mycompany.nova.service.dto.EcheancierMoisDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.EcheancierMois}.
 */
@RestController
@RequestMapping("/api/echeancier-mois")
public class EcheancierMoisResource {

    private static final Logger LOG = LoggerFactory.getLogger(EcheancierMoisResource.class);

    private static final String ENTITY_NAME = "echeancierMois";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final EcheancierMoisService echeancierMoisService;

    private final EcheancierMoisRepository echeancierMoisRepository;

    public EcheancierMoisResource(EcheancierMoisService echeancierMoisService, EcheancierMoisRepository echeancierMoisRepository) {
        this.echeancierMoisService = echeancierMoisService;
        this.echeancierMoisRepository = echeancierMoisRepository;
    }

    /**
     * {@code POST  /echeancier-mois} : Create a new echeancierMois.
     *
     * @param echeancierMoisDTO the echeancierMoisDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new echeancierMoisDTO, or with status {@code 400 (Bad Request)} if the echeancierMois has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<EcheancierMoisDTO>> createEcheancierMois(@RequestBody EcheancierMoisDTO echeancierMoisDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save EcheancierMois : {}", echeancierMoisDTO);
        if (echeancierMoisDTO.getId() != null) {
            throw new BadRequestAlertException("A new echeancierMois cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return echeancierMoisService
            .save(echeancierMoisDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/echeancier-mois/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /echeancier-mois/:id} : Updates an existing echeancierMois.
     *
     * @param id the id of the echeancierMoisDTO to save.
     * @param echeancierMoisDTO the echeancierMoisDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated echeancierMoisDTO,
     * or with status {@code 400 (Bad Request)} if the echeancierMoisDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the echeancierMoisDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<EcheancierMoisDTO>> updateEcheancierMois(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EcheancierMoisDTO echeancierMoisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EcheancierMois : {}, {}", id, echeancierMoisDTO);
        if (echeancierMoisDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, echeancierMoisDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return echeancierMoisRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return echeancierMoisService
                    .update(echeancierMoisDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /echeancier-mois/:id} : Partial updates given fields of an existing echeancierMois, field will ignore if it is null
     *
     * @param id the id of the echeancierMoisDTO to save.
     * @param echeancierMoisDTO the echeancierMoisDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated echeancierMoisDTO,
     * or with status {@code 400 (Bad Request)} if the echeancierMoisDTO is not valid,
     * or with status {@code 404 (Not Found)} if the echeancierMoisDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the echeancierMoisDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<EcheancierMoisDTO>> partialUpdateEcheancierMois(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EcheancierMoisDTO echeancierMoisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update EcheancierMois partially : {}, {}", id, echeancierMoisDTO);
        if (echeancierMoisDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, echeancierMoisDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return echeancierMoisRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<EcheancierMoisDTO> result = echeancierMoisService.partialUpdate(echeancierMoisDTO);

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
     * {@code GET  /echeancier-mois} : get all the echeancierMois.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of echeancierMois in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<EcheancierMoisDTO>>> getAllEcheancierMois(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of EcheancierMois");
        return echeancierMoisService
            .countAll()
            .zipWith(echeancierMoisService.findAll(pageable).collectList())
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
     * {@code GET  /echeancier-mois/:id} : get the "id" echeancierMois.
     *
     * @param id the id of the echeancierMoisDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the echeancierMoisDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<EcheancierMoisDTO>> getEcheancierMois(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EcheancierMois : {}", id);
        Mono<EcheancierMoisDTO> echeancierMoisDTO = echeancierMoisService.findOne(id);
        return ResponseUtil.wrapOrNotFound(echeancierMoisDTO);
    }

    /**
     * {@code DELETE  /echeancier-mois/:id} : delete the "id" echeancierMois.
     *
     * @param id the id of the echeancierMoisDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteEcheancierMois(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EcheancierMois : {}", id);
        return echeancierMoisService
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
