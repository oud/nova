package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.EcheancierMoisCreanceRepository;
import com.mycompany.nova.service.EcheancierMoisCreanceService;
import com.mycompany.nova.service.dto.EcheancierMoisCreanceDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.EcheancierMoisCreance}.
 */
@RestController
@RequestMapping("/api/echeancier-mois-creances")
public class EcheancierMoisCreanceResource {

    private static final Logger LOG = LoggerFactory.getLogger(EcheancierMoisCreanceResource.class);

    private static final String ENTITY_NAME = "echeancierMoisCreance";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final EcheancierMoisCreanceService echeancierMoisCreanceService;

    private final EcheancierMoisCreanceRepository echeancierMoisCreanceRepository;

    public EcheancierMoisCreanceResource(
        EcheancierMoisCreanceService echeancierMoisCreanceService,
        EcheancierMoisCreanceRepository echeancierMoisCreanceRepository
    ) {
        this.echeancierMoisCreanceService = echeancierMoisCreanceService;
        this.echeancierMoisCreanceRepository = echeancierMoisCreanceRepository;
    }

    /**
     * {@code POST  /echeancier-mois-creances} : Create a new echeancierMoisCreance.
     *
     * @param echeancierMoisCreanceDTO the echeancierMoisCreanceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new echeancierMoisCreanceDTO, or with status {@code 400 (Bad Request)} if the echeancierMoisCreance has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<EcheancierMoisCreanceDTO>> createEcheancierMoisCreance(
        @RequestBody EcheancierMoisCreanceDTO echeancierMoisCreanceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save EcheancierMoisCreance : {}", echeancierMoisCreanceDTO);
        if (echeancierMoisCreanceDTO.getId() != null) {
            throw new BadRequestAlertException("A new echeancierMoisCreance cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return echeancierMoisCreanceService
            .save(echeancierMoisCreanceDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/echeancier-mois-creances/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /echeancier-mois-creances/:id} : Updates an existing echeancierMoisCreance.
     *
     * @param id the id of the echeancierMoisCreanceDTO to save.
     * @param echeancierMoisCreanceDTO the echeancierMoisCreanceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated echeancierMoisCreanceDTO,
     * or with status {@code 400 (Bad Request)} if the echeancierMoisCreanceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the echeancierMoisCreanceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<EcheancierMoisCreanceDTO>> updateEcheancierMoisCreance(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EcheancierMoisCreanceDTO echeancierMoisCreanceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EcheancierMoisCreance : {}, {}", id, echeancierMoisCreanceDTO);
        if (echeancierMoisCreanceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, echeancierMoisCreanceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return echeancierMoisCreanceRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return echeancierMoisCreanceService
                    .update(echeancierMoisCreanceDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /echeancier-mois-creances/:id} : Partial updates given fields of an existing echeancierMoisCreance, field will ignore if it is null
     *
     * @param id the id of the echeancierMoisCreanceDTO to save.
     * @param echeancierMoisCreanceDTO the echeancierMoisCreanceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated echeancierMoisCreanceDTO,
     * or with status {@code 400 (Bad Request)} if the echeancierMoisCreanceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the echeancierMoisCreanceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the echeancierMoisCreanceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<EcheancierMoisCreanceDTO>> partialUpdateEcheancierMoisCreance(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EcheancierMoisCreanceDTO echeancierMoisCreanceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update EcheancierMoisCreance partially : {}, {}", id, echeancierMoisCreanceDTO);
        if (echeancierMoisCreanceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, echeancierMoisCreanceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return echeancierMoisCreanceRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<EcheancierMoisCreanceDTO> result = echeancierMoisCreanceService.partialUpdate(echeancierMoisCreanceDTO);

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
     * {@code GET  /echeancier-mois-creances} : get all the echeancierMoisCreances.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of echeancierMoisCreances in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<EcheancierMoisCreanceDTO>>> getAllEcheancierMoisCreances(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of EcheancierMoisCreances");
        return echeancierMoisCreanceService
            .countAll()
            .zipWith(echeancierMoisCreanceService.findAll(pageable).collectList())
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
     * {@code GET  /echeancier-mois-creances/:id} : get the "id" echeancierMoisCreance.
     *
     * @param id the id of the echeancierMoisCreanceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the echeancierMoisCreanceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<EcheancierMoisCreanceDTO>> getEcheancierMoisCreance(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EcheancierMoisCreance : {}", id);
        Mono<EcheancierMoisCreanceDTO> echeancierMoisCreanceDTO = echeancierMoisCreanceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(echeancierMoisCreanceDTO);
    }

    /**
     * {@code DELETE  /echeancier-mois-creances/:id} : delete the "id" echeancierMoisCreance.
     *
     * @param id the id of the echeancierMoisCreanceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteEcheancierMoisCreance(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EcheancierMoisCreance : {}", id);
        return echeancierMoisCreanceService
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
