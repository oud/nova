package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.SituationProRepository;
import com.mycompany.nova.service.SituationProService;
import com.mycompany.nova.service.dto.SituationProDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.SituationPro}.
 */
@RestController
@RequestMapping("/api/situation-pros")
public class SituationProResource {

    private static final Logger LOG = LoggerFactory.getLogger(SituationProResource.class);

    private static final String ENTITY_NAME = "situationPro";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final SituationProService situationProService;

    private final SituationProRepository situationProRepository;

    public SituationProResource(SituationProService situationProService, SituationProRepository situationProRepository) {
        this.situationProService = situationProService;
        this.situationProRepository = situationProRepository;
    }

    /**
     * {@code POST  /situation-pros} : Create a new situationPro.
     *
     * @param situationProDTO the situationProDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new situationProDTO, or with status {@code 400 (Bad Request)} if the situationPro has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<SituationProDTO>> createSituationPro(@RequestBody SituationProDTO situationProDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save SituationPro : {}", situationProDTO);
        if (situationProDTO.getId() != null) {
            throw new BadRequestAlertException("A new situationPro cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return situationProService
            .save(situationProDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/situation-pros/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /situation-pros/:id} : Updates an existing situationPro.
     *
     * @param id the id of the situationProDTO to save.
     * @param situationProDTO the situationProDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated situationProDTO,
     * or with status {@code 400 (Bad Request)} if the situationProDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the situationProDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<SituationProDTO>> updateSituationPro(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SituationProDTO situationProDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update SituationPro : {}, {}", id, situationProDTO);
        if (situationProDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, situationProDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return situationProRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return situationProService
                    .update(situationProDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /situation-pros/:id} : Partial updates given fields of an existing situationPro, field will ignore if it is null
     *
     * @param id the id of the situationProDTO to save.
     * @param situationProDTO the situationProDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated situationProDTO,
     * or with status {@code 400 (Bad Request)} if the situationProDTO is not valid,
     * or with status {@code 404 (Not Found)} if the situationProDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the situationProDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<SituationProDTO>> partialUpdateSituationPro(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody SituationProDTO situationProDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update SituationPro partially : {}, {}", id, situationProDTO);
        if (situationProDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, situationProDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return situationProRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<SituationProDTO> result = situationProService.partialUpdate(situationProDTO);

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
     * {@code GET  /situation-pros} : get all the situationPros.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of situationPros in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<SituationProDTO>>> getAllSituationPros(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of SituationPros");
        return situationProService
            .countAll()
            .zipWith(situationProService.findAll(pageable).collectList())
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
     * {@code GET  /situation-pros/:id} : get the "id" situationPro.
     *
     * @param id the id of the situationProDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the situationProDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<SituationProDTO>> getSituationPro(@PathVariable("id") Long id) {
        LOG.debug("REST request to get SituationPro : {}", id);
        Mono<SituationProDTO> situationProDTO = situationProService.findOne(id);
        return ResponseUtil.wrapOrNotFound(situationProDTO);
    }

    /**
     * {@code DELETE  /situation-pros/:id} : delete the "id" situationPro.
     *
     * @param id the id of the situationProDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteSituationPro(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete SituationPro : {}", id);
        return situationProService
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
