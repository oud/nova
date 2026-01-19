package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.ModePaiementRepository;
import com.mycompany.nova.service.ModePaiementService;
import com.mycompany.nova.service.dto.ModePaiementDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.ModePaiement}.
 */
@RestController
@RequestMapping("/api/mode-paiements")
public class ModePaiementResource {

    private static final Logger LOG = LoggerFactory.getLogger(ModePaiementResource.class);

    private static final String ENTITY_NAME = "modePaiement";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final ModePaiementService modePaiementService;

    private final ModePaiementRepository modePaiementRepository;

    public ModePaiementResource(ModePaiementService modePaiementService, ModePaiementRepository modePaiementRepository) {
        this.modePaiementService = modePaiementService;
        this.modePaiementRepository = modePaiementRepository;
    }

    /**
     * {@code POST  /mode-paiements} : Create a new modePaiement.
     *
     * @param modePaiementDTO the modePaiementDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new modePaiementDTO, or with status {@code 400 (Bad Request)} if the modePaiement has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<ModePaiementDTO>> createModePaiement(@RequestBody ModePaiementDTO modePaiementDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save ModePaiement : {}", modePaiementDTO);
        if (modePaiementDTO.getId() != null) {
            throw new BadRequestAlertException("A new modePaiement cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return modePaiementService
            .save(modePaiementDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/mode-paiements/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /mode-paiements/:id} : Updates an existing modePaiement.
     *
     * @param id the id of the modePaiementDTO to save.
     * @param modePaiementDTO the modePaiementDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated modePaiementDTO,
     * or with status {@code 400 (Bad Request)} if the modePaiementDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the modePaiementDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<ModePaiementDTO>> updateModePaiement(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ModePaiementDTO modePaiementDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ModePaiement : {}, {}", id, modePaiementDTO);
        if (modePaiementDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, modePaiementDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return modePaiementRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return modePaiementService
                    .update(modePaiementDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /mode-paiements/:id} : Partial updates given fields of an existing modePaiement, field will ignore if it is null
     *
     * @param id the id of the modePaiementDTO to save.
     * @param modePaiementDTO the modePaiementDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated modePaiementDTO,
     * or with status {@code 400 (Bad Request)} if the modePaiementDTO is not valid,
     * or with status {@code 404 (Not Found)} if the modePaiementDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the modePaiementDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<ModePaiementDTO>> partialUpdateModePaiement(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody ModePaiementDTO modePaiementDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update ModePaiement partially : {}, {}", id, modePaiementDTO);
        if (modePaiementDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, modePaiementDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return modePaiementRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<ModePaiementDTO> result = modePaiementService.partialUpdate(modePaiementDTO);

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
     * {@code GET  /mode-paiements} : get all the modePaiements.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of modePaiements in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<ModePaiementDTO>>> getAllModePaiements(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of ModePaiements");
        return modePaiementService
            .countAll()
            .zipWith(modePaiementService.findAll(pageable).collectList())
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
     * {@code GET  /mode-paiements/:id} : get the "id" modePaiement.
     *
     * @param id the id of the modePaiementDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the modePaiementDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<ModePaiementDTO>> getModePaiement(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ModePaiement : {}", id);
        Mono<ModePaiementDTO> modePaiementDTO = modePaiementService.findOne(id);
        return ResponseUtil.wrapOrNotFound(modePaiementDTO);
    }

    /**
     * {@code DELETE  /mode-paiements/:id} : delete the "id" modePaiement.
     *
     * @param id the id of the modePaiementDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteModePaiement(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ModePaiement : {}", id);
        return modePaiementService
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
