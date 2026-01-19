package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.TitreExecutoireRepository;
import com.mycompany.nova.service.TitreExecutoireService;
import com.mycompany.nova.service.dto.TitreExecutoireDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.TitreExecutoire}.
 */
@RestController
@RequestMapping("/api/titre-executoires")
public class TitreExecutoireResource {

    private static final Logger LOG = LoggerFactory.getLogger(TitreExecutoireResource.class);

    private static final String ENTITY_NAME = "titreExecutoire";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final TitreExecutoireService titreExecutoireService;

    private final TitreExecutoireRepository titreExecutoireRepository;

    public TitreExecutoireResource(TitreExecutoireService titreExecutoireService, TitreExecutoireRepository titreExecutoireRepository) {
        this.titreExecutoireService = titreExecutoireService;
        this.titreExecutoireRepository = titreExecutoireRepository;
    }

    /**
     * {@code POST  /titre-executoires} : Create a new titreExecutoire.
     *
     * @param titreExecutoireDTO the titreExecutoireDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new titreExecutoireDTO, or with status {@code 400 (Bad Request)} if the titreExecutoire has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<TitreExecutoireDTO>> createTitreExecutoire(@RequestBody TitreExecutoireDTO titreExecutoireDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save TitreExecutoire : {}", titreExecutoireDTO);
        if (titreExecutoireDTO.getId() != null) {
            throw new BadRequestAlertException("A new titreExecutoire cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return titreExecutoireService
            .save(titreExecutoireDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/titre-executoires/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /titre-executoires/:id} : Updates an existing titreExecutoire.
     *
     * @param id the id of the titreExecutoireDTO to save.
     * @param titreExecutoireDTO the titreExecutoireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated titreExecutoireDTO,
     * or with status {@code 400 (Bad Request)} if the titreExecutoireDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the titreExecutoireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<TitreExecutoireDTO>> updateTitreExecutoire(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TitreExecutoireDTO titreExecutoireDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update TitreExecutoire : {}, {}", id, titreExecutoireDTO);
        if (titreExecutoireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, titreExecutoireDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return titreExecutoireRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return titreExecutoireService
                    .update(titreExecutoireDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /titre-executoires/:id} : Partial updates given fields of an existing titreExecutoire, field will ignore if it is null
     *
     * @param id the id of the titreExecutoireDTO to save.
     * @param titreExecutoireDTO the titreExecutoireDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated titreExecutoireDTO,
     * or with status {@code 400 (Bad Request)} if the titreExecutoireDTO is not valid,
     * or with status {@code 404 (Not Found)} if the titreExecutoireDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the titreExecutoireDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<TitreExecutoireDTO>> partialUpdateTitreExecutoire(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody TitreExecutoireDTO titreExecutoireDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update TitreExecutoire partially : {}, {}", id, titreExecutoireDTO);
        if (titreExecutoireDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, titreExecutoireDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return titreExecutoireRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<TitreExecutoireDTO> result = titreExecutoireService.partialUpdate(titreExecutoireDTO);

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
     * {@code GET  /titre-executoires} : get all the titreExecutoires.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of titreExecutoires in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<TitreExecutoireDTO>>> getAllTitreExecutoires(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of TitreExecutoires");
        return titreExecutoireService
            .countAll()
            .zipWith(titreExecutoireService.findAll(pageable).collectList())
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
     * {@code GET  /titre-executoires/:id} : get the "id" titreExecutoire.
     *
     * @param id the id of the titreExecutoireDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the titreExecutoireDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<TitreExecutoireDTO>> getTitreExecutoire(@PathVariable("id") Long id) {
        LOG.debug("REST request to get TitreExecutoire : {}", id);
        Mono<TitreExecutoireDTO> titreExecutoireDTO = titreExecutoireService.findOne(id);
        return ResponseUtil.wrapOrNotFound(titreExecutoireDTO);
    }

    /**
     * {@code DELETE  /titre-executoires/:id} : delete the "id" titreExecutoire.
     *
     * @param id the id of the titreExecutoireDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteTitreExecutoire(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete TitreExecutoire : {}", id);
        return titreExecutoireService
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
