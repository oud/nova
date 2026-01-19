package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.EtatDetteMoisRepository;
import com.mycompany.nova.service.EtatDetteMoisService;
import com.mycompany.nova.service.dto.EtatDetteMoisDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.EtatDetteMois}.
 */
@RestController
@RequestMapping("/api/etat-dette-mois")
public class EtatDetteMoisResource {

    private static final Logger LOG = LoggerFactory.getLogger(EtatDetteMoisResource.class);

    private static final String ENTITY_NAME = "etatDetteMois";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final EtatDetteMoisService etatDetteMoisService;

    private final EtatDetteMoisRepository etatDetteMoisRepository;

    public EtatDetteMoisResource(EtatDetteMoisService etatDetteMoisService, EtatDetteMoisRepository etatDetteMoisRepository) {
        this.etatDetteMoisService = etatDetteMoisService;
        this.etatDetteMoisRepository = etatDetteMoisRepository;
    }

    /**
     * {@code POST  /etat-dette-mois} : Create a new etatDetteMois.
     *
     * @param etatDetteMoisDTO the etatDetteMoisDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new etatDetteMoisDTO, or with status {@code 400 (Bad Request)} if the etatDetteMois has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<EtatDetteMoisDTO>> createEtatDetteMois(@RequestBody EtatDetteMoisDTO etatDetteMoisDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save EtatDetteMois : {}", etatDetteMoisDTO);
        if (etatDetteMoisDTO.getId() != null) {
            throw new BadRequestAlertException("A new etatDetteMois cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return etatDetteMoisService
            .save(etatDetteMoisDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/etat-dette-mois/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /etat-dette-mois/:id} : Updates an existing etatDetteMois.
     *
     * @param id the id of the etatDetteMoisDTO to save.
     * @param etatDetteMoisDTO the etatDetteMoisDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated etatDetteMoisDTO,
     * or with status {@code 400 (Bad Request)} if the etatDetteMoisDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the etatDetteMoisDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<EtatDetteMoisDTO>> updateEtatDetteMois(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EtatDetteMoisDTO etatDetteMoisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EtatDetteMois : {}, {}", id, etatDetteMoisDTO);
        if (etatDetteMoisDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, etatDetteMoisDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return etatDetteMoisRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return etatDetteMoisService
                    .update(etatDetteMoisDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /etat-dette-mois/:id} : Partial updates given fields of an existing etatDetteMois, field will ignore if it is null
     *
     * @param id the id of the etatDetteMoisDTO to save.
     * @param etatDetteMoisDTO the etatDetteMoisDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated etatDetteMoisDTO,
     * or with status {@code 400 (Bad Request)} if the etatDetteMoisDTO is not valid,
     * or with status {@code 404 (Not Found)} if the etatDetteMoisDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the etatDetteMoisDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<EtatDetteMoisDTO>> partialUpdateEtatDetteMois(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EtatDetteMoisDTO etatDetteMoisDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update EtatDetteMois partially : {}, {}", id, etatDetteMoisDTO);
        if (etatDetteMoisDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, etatDetteMoisDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return etatDetteMoisRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<EtatDetteMoisDTO> result = etatDetteMoisService.partialUpdate(etatDetteMoisDTO);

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
     * {@code GET  /etat-dette-mois} : get all the etatDetteMois.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of etatDetteMois in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<EtatDetteMoisDTO>>> getAllEtatDetteMois(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of EtatDetteMois");
        return etatDetteMoisService
            .countAll()
            .zipWith(etatDetteMoisService.findAll(pageable).collectList())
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
     * {@code GET  /etat-dette-mois/:id} : get the "id" etatDetteMois.
     *
     * @param id the id of the etatDetteMoisDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the etatDetteMoisDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<EtatDetteMoisDTO>> getEtatDetteMois(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EtatDetteMois : {}", id);
        Mono<EtatDetteMoisDTO> etatDetteMoisDTO = etatDetteMoisService.findOne(id);
        return ResponseUtil.wrapOrNotFound(etatDetteMoisDTO);
    }

    /**
     * {@code DELETE  /etat-dette-mois/:id} : delete the "id" etatDetteMois.
     *
     * @param id the id of the etatDetteMoisDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteEtatDetteMois(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EtatDetteMois : {}", id);
        return etatDetteMoisService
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
