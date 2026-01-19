package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.EtatDetteCreanceRepository;
import com.mycompany.nova.service.EtatDetteCreanceService;
import com.mycompany.nova.service.dto.EtatDetteCreanceDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.EtatDetteCreance}.
 */
@RestController
@RequestMapping("/api/etat-dette-creances")
public class EtatDetteCreanceResource {

    private static final Logger LOG = LoggerFactory.getLogger(EtatDetteCreanceResource.class);

    private static final String ENTITY_NAME = "etatDetteCreance";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final EtatDetteCreanceService etatDetteCreanceService;

    private final EtatDetteCreanceRepository etatDetteCreanceRepository;

    public EtatDetteCreanceResource(
        EtatDetteCreanceService etatDetteCreanceService,
        EtatDetteCreanceRepository etatDetteCreanceRepository
    ) {
        this.etatDetteCreanceService = etatDetteCreanceService;
        this.etatDetteCreanceRepository = etatDetteCreanceRepository;
    }

    /**
     * {@code POST  /etat-dette-creances} : Create a new etatDetteCreance.
     *
     * @param etatDetteCreanceDTO the etatDetteCreanceDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new etatDetteCreanceDTO, or with status {@code 400 (Bad Request)} if the etatDetteCreance has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<EtatDetteCreanceDTO>> createEtatDetteCreance(@RequestBody EtatDetteCreanceDTO etatDetteCreanceDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save EtatDetteCreance : {}", etatDetteCreanceDTO);
        if (etatDetteCreanceDTO.getId() != null) {
            throw new BadRequestAlertException("A new etatDetteCreance cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return etatDetteCreanceService
            .save(etatDetteCreanceDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/etat-dette-creances/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /etat-dette-creances/:id} : Updates an existing etatDetteCreance.
     *
     * @param id the id of the etatDetteCreanceDTO to save.
     * @param etatDetteCreanceDTO the etatDetteCreanceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated etatDetteCreanceDTO,
     * or with status {@code 400 (Bad Request)} if the etatDetteCreanceDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the etatDetteCreanceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<EtatDetteCreanceDTO>> updateEtatDetteCreance(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EtatDetteCreanceDTO etatDetteCreanceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EtatDetteCreance : {}, {}", id, etatDetteCreanceDTO);
        if (etatDetteCreanceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, etatDetteCreanceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return etatDetteCreanceRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return etatDetteCreanceService
                    .update(etatDetteCreanceDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /etat-dette-creances/:id} : Partial updates given fields of an existing etatDetteCreance, field will ignore if it is null
     *
     * @param id the id of the etatDetteCreanceDTO to save.
     * @param etatDetteCreanceDTO the etatDetteCreanceDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated etatDetteCreanceDTO,
     * or with status {@code 400 (Bad Request)} if the etatDetteCreanceDTO is not valid,
     * or with status {@code 404 (Not Found)} if the etatDetteCreanceDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the etatDetteCreanceDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<EtatDetteCreanceDTO>> partialUpdateEtatDetteCreance(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EtatDetteCreanceDTO etatDetteCreanceDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update EtatDetteCreance partially : {}, {}", id, etatDetteCreanceDTO);
        if (etatDetteCreanceDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, etatDetteCreanceDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return etatDetteCreanceRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<EtatDetteCreanceDTO> result = etatDetteCreanceService.partialUpdate(etatDetteCreanceDTO);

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
     * {@code GET  /etat-dette-creances} : get all the etatDetteCreances.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of etatDetteCreances in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<EtatDetteCreanceDTO>>> getAllEtatDetteCreances(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of EtatDetteCreances");
        return etatDetteCreanceService
            .countAll()
            .zipWith(etatDetteCreanceService.findAll(pageable).collectList())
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
     * {@code GET  /etat-dette-creances/:id} : get the "id" etatDetteCreance.
     *
     * @param id the id of the etatDetteCreanceDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the etatDetteCreanceDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<EtatDetteCreanceDTO>> getEtatDetteCreance(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EtatDetteCreance : {}", id);
        Mono<EtatDetteCreanceDTO> etatDetteCreanceDTO = etatDetteCreanceService.findOne(id);
        return ResponseUtil.wrapOrNotFound(etatDetteCreanceDTO);
    }

    /**
     * {@code DELETE  /etat-dette-creances/:id} : delete the "id" etatDetteCreance.
     *
     * @param id the id of the etatDetteCreanceDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteEtatDetteCreance(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EtatDetteCreance : {}", id);
        return etatDetteCreanceService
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
