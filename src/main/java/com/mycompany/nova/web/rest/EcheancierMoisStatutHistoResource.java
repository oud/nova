package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.EcheancierMoisStatutHistoRepository;
import com.mycompany.nova.service.EcheancierMoisStatutHistoService;
import com.mycompany.nova.service.dto.EcheancierMoisStatutHistoDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.EcheancierMoisStatutHisto}.
 */
@RestController
@RequestMapping("/api/echeancier-mois-statut-histos")
public class EcheancierMoisStatutHistoResource {

    private static final Logger LOG = LoggerFactory.getLogger(EcheancierMoisStatutHistoResource.class);

    private static final String ENTITY_NAME = "echeancierMoisStatutHisto";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final EcheancierMoisStatutHistoService echeancierMoisStatutHistoService;

    private final EcheancierMoisStatutHistoRepository echeancierMoisStatutHistoRepository;

    public EcheancierMoisStatutHistoResource(
        EcheancierMoisStatutHistoService echeancierMoisStatutHistoService,
        EcheancierMoisStatutHistoRepository echeancierMoisStatutHistoRepository
    ) {
        this.echeancierMoisStatutHistoService = echeancierMoisStatutHistoService;
        this.echeancierMoisStatutHistoRepository = echeancierMoisStatutHistoRepository;
    }

    /**
     * {@code POST  /echeancier-mois-statut-histos} : Create a new echeancierMoisStatutHisto.
     *
     * @param echeancierMoisStatutHistoDTO the echeancierMoisStatutHistoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new echeancierMoisStatutHistoDTO, or with status {@code 400 (Bad Request)} if the echeancierMoisStatutHisto has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<EcheancierMoisStatutHistoDTO>> createEcheancierMoisStatutHisto(
        @RequestBody EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save EcheancierMoisStatutHisto : {}", echeancierMoisStatutHistoDTO);
        if (echeancierMoisStatutHistoDTO.getId() != null) {
            throw new BadRequestAlertException("A new echeancierMoisStatutHisto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return echeancierMoisStatutHistoService
            .save(echeancierMoisStatutHistoDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/echeancier-mois-statut-histos/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /echeancier-mois-statut-histos/:id} : Updates an existing echeancierMoisStatutHisto.
     *
     * @param id the id of the echeancierMoisStatutHistoDTO to save.
     * @param echeancierMoisStatutHistoDTO the echeancierMoisStatutHistoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated echeancierMoisStatutHistoDTO,
     * or with status {@code 400 (Bad Request)} if the echeancierMoisStatutHistoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the echeancierMoisStatutHistoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<EcheancierMoisStatutHistoDTO>> updateEcheancierMoisStatutHisto(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update EcheancierMoisStatutHisto : {}, {}", id, echeancierMoisStatutHistoDTO);
        if (echeancierMoisStatutHistoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, echeancierMoisStatutHistoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return echeancierMoisStatutHistoRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return echeancierMoisStatutHistoService
                    .update(echeancierMoisStatutHistoDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /echeancier-mois-statut-histos/:id} : Partial updates given fields of an existing echeancierMoisStatutHisto, field will ignore if it is null
     *
     * @param id the id of the echeancierMoisStatutHistoDTO to save.
     * @param echeancierMoisStatutHistoDTO the echeancierMoisStatutHistoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated echeancierMoisStatutHistoDTO,
     * or with status {@code 400 (Bad Request)} if the echeancierMoisStatutHistoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the echeancierMoisStatutHistoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the echeancierMoisStatutHistoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<EcheancierMoisStatutHistoDTO>> partialUpdateEcheancierMoisStatutHisto(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update EcheancierMoisStatutHisto partially : {}, {}", id, echeancierMoisStatutHistoDTO);
        if (echeancierMoisStatutHistoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, echeancierMoisStatutHistoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return echeancierMoisStatutHistoRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<EcheancierMoisStatutHistoDTO> result = echeancierMoisStatutHistoService.partialUpdate(echeancierMoisStatutHistoDTO);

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
     * {@code GET  /echeancier-mois-statut-histos} : get all the echeancierMoisStatutHistos.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of echeancierMoisStatutHistos in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<EcheancierMoisStatutHistoDTO>>> getAllEcheancierMoisStatutHistos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of EcheancierMoisStatutHistos");
        return echeancierMoisStatutHistoService
            .countAll()
            .zipWith(echeancierMoisStatutHistoService.findAll(pageable).collectList())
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
     * {@code GET  /echeancier-mois-statut-histos/:id} : get the "id" echeancierMoisStatutHisto.
     *
     * @param id the id of the echeancierMoisStatutHistoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the echeancierMoisStatutHistoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<EcheancierMoisStatutHistoDTO>> getEcheancierMoisStatutHisto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get EcheancierMoisStatutHisto : {}", id);
        Mono<EcheancierMoisStatutHistoDTO> echeancierMoisStatutHistoDTO = echeancierMoisStatutHistoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(echeancierMoisStatutHistoDTO);
    }

    /**
     * {@code DELETE  /echeancier-mois-statut-histos/:id} : delete the "id" echeancierMoisStatutHisto.
     *
     * @param id the id of the echeancierMoisStatutHistoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteEcheancierMoisStatutHisto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete EcheancierMoisStatutHisto : {}", id);
        return echeancierMoisStatutHistoService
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
