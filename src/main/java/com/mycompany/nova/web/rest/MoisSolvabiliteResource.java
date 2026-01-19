package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.MoisSolvabiliteRepository;
import com.mycompany.nova.service.MoisSolvabiliteService;
import com.mycompany.nova.service.dto.MoisSolvabiliteDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.MoisSolvabilite}.
 */
@RestController
@RequestMapping("/api/mois-solvabilites")
public class MoisSolvabiliteResource {

    private static final Logger LOG = LoggerFactory.getLogger(MoisSolvabiliteResource.class);

    private static final String ENTITY_NAME = "moisSolvabilite";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final MoisSolvabiliteService moisSolvabiliteService;

    private final MoisSolvabiliteRepository moisSolvabiliteRepository;

    public MoisSolvabiliteResource(MoisSolvabiliteService moisSolvabiliteService, MoisSolvabiliteRepository moisSolvabiliteRepository) {
        this.moisSolvabiliteService = moisSolvabiliteService;
        this.moisSolvabiliteRepository = moisSolvabiliteRepository;
    }

    /**
     * {@code POST  /mois-solvabilites} : Create a new moisSolvabilite.
     *
     * @param moisSolvabiliteDTO the moisSolvabiliteDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new moisSolvabiliteDTO, or with status {@code 400 (Bad Request)} if the moisSolvabilite has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<MoisSolvabiliteDTO>> createMoisSolvabilite(@RequestBody MoisSolvabiliteDTO moisSolvabiliteDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save MoisSolvabilite : {}", moisSolvabiliteDTO);
        if (moisSolvabiliteDTO.getId() != null) {
            throw new BadRequestAlertException("A new moisSolvabilite cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return moisSolvabiliteService
            .save(moisSolvabiliteDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/mois-solvabilites/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /mois-solvabilites/:id} : Updates an existing moisSolvabilite.
     *
     * @param id the id of the moisSolvabiliteDTO to save.
     * @param moisSolvabiliteDTO the moisSolvabiliteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated moisSolvabiliteDTO,
     * or with status {@code 400 (Bad Request)} if the moisSolvabiliteDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the moisSolvabiliteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<MoisSolvabiliteDTO>> updateMoisSolvabilite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MoisSolvabiliteDTO moisSolvabiliteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update MoisSolvabilite : {}, {}", id, moisSolvabiliteDTO);
        if (moisSolvabiliteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, moisSolvabiliteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return moisSolvabiliteRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return moisSolvabiliteService
                    .update(moisSolvabiliteDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /mois-solvabilites/:id} : Partial updates given fields of an existing moisSolvabilite, field will ignore if it is null
     *
     * @param id the id of the moisSolvabiliteDTO to save.
     * @param moisSolvabiliteDTO the moisSolvabiliteDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated moisSolvabiliteDTO,
     * or with status {@code 400 (Bad Request)} if the moisSolvabiliteDTO is not valid,
     * or with status {@code 404 (Not Found)} if the moisSolvabiliteDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the moisSolvabiliteDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<MoisSolvabiliteDTO>> partialUpdateMoisSolvabilite(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody MoisSolvabiliteDTO moisSolvabiliteDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update MoisSolvabilite partially : {}, {}", id, moisSolvabiliteDTO);
        if (moisSolvabiliteDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, moisSolvabiliteDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return moisSolvabiliteRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<MoisSolvabiliteDTO> result = moisSolvabiliteService.partialUpdate(moisSolvabiliteDTO);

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
     * {@code GET  /mois-solvabilites} : get all the moisSolvabilites.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of moisSolvabilites in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<MoisSolvabiliteDTO>>> getAllMoisSolvabilites(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of MoisSolvabilites");
        return moisSolvabiliteService
            .countAll()
            .zipWith(moisSolvabiliteService.findAll(pageable).collectList())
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
     * {@code GET  /mois-solvabilites/:id} : get the "id" moisSolvabilite.
     *
     * @param id the id of the moisSolvabiliteDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the moisSolvabiliteDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<MoisSolvabiliteDTO>> getMoisSolvabilite(@PathVariable("id") Long id) {
        LOG.debug("REST request to get MoisSolvabilite : {}", id);
        Mono<MoisSolvabiliteDTO> moisSolvabiliteDTO = moisSolvabiliteService.findOne(id);
        return ResponseUtil.wrapOrNotFound(moisSolvabiliteDTO);
    }

    /**
     * {@code DELETE  /mois-solvabilites/:id} : delete the "id" moisSolvabilite.
     *
     * @param id the id of the moisSolvabiliteDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteMoisSolvabilite(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete MoisSolvabilite : {}", id);
        return moisSolvabiliteService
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
