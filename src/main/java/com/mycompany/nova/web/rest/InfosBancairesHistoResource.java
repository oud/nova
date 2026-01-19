package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.InfosBancairesHistoRepository;
import com.mycompany.nova.service.InfosBancairesHistoService;
import com.mycompany.nova.service.dto.InfosBancairesHistoDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.InfosBancairesHisto}.
 */
@RestController
@RequestMapping("/api/infos-bancaires-histos")
public class InfosBancairesHistoResource {

    private static final Logger LOG = LoggerFactory.getLogger(InfosBancairesHistoResource.class);

    private static final String ENTITY_NAME = "infosBancairesHisto";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final InfosBancairesHistoService infosBancairesHistoService;

    private final InfosBancairesHistoRepository infosBancairesHistoRepository;

    public InfosBancairesHistoResource(
        InfosBancairesHistoService infosBancairesHistoService,
        InfosBancairesHistoRepository infosBancairesHistoRepository
    ) {
        this.infosBancairesHistoService = infosBancairesHistoService;
        this.infosBancairesHistoRepository = infosBancairesHistoRepository;
    }

    /**
     * {@code POST  /infos-bancaires-histos} : Create a new infosBancairesHisto.
     *
     * @param infosBancairesHistoDTO the infosBancairesHistoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new infosBancairesHistoDTO, or with status {@code 400 (Bad Request)} if the infosBancairesHisto has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<InfosBancairesHistoDTO>> createInfosBancairesHisto(
        @RequestBody InfosBancairesHistoDTO infosBancairesHistoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save InfosBancairesHisto : {}", infosBancairesHistoDTO);
        if (infosBancairesHistoDTO.getId() != null) {
            throw new BadRequestAlertException("A new infosBancairesHisto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return infosBancairesHistoService
            .save(infosBancairesHistoDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/infos-bancaires-histos/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /infos-bancaires-histos/:id} : Updates an existing infosBancairesHisto.
     *
     * @param id the id of the infosBancairesHistoDTO to save.
     * @param infosBancairesHistoDTO the infosBancairesHistoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated infosBancairesHistoDTO,
     * or with status {@code 400 (Bad Request)} if the infosBancairesHistoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the infosBancairesHistoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<InfosBancairesHistoDTO>> updateInfosBancairesHisto(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody InfosBancairesHistoDTO infosBancairesHistoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update InfosBancairesHisto : {}, {}", id, infosBancairesHistoDTO);
        if (infosBancairesHistoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, infosBancairesHistoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return infosBancairesHistoRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return infosBancairesHistoService
                    .update(infosBancairesHistoDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /infos-bancaires-histos/:id} : Partial updates given fields of an existing infosBancairesHisto, field will ignore if it is null
     *
     * @param id the id of the infosBancairesHistoDTO to save.
     * @param infosBancairesHistoDTO the infosBancairesHistoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated infosBancairesHistoDTO,
     * or with status {@code 400 (Bad Request)} if the infosBancairesHistoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the infosBancairesHistoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the infosBancairesHistoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<InfosBancairesHistoDTO>> partialUpdateInfosBancairesHisto(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody InfosBancairesHistoDTO infosBancairesHistoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update InfosBancairesHisto partially : {}, {}", id, infosBancairesHistoDTO);
        if (infosBancairesHistoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, infosBancairesHistoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return infosBancairesHistoRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<InfosBancairesHistoDTO> result = infosBancairesHistoService.partialUpdate(infosBancairesHistoDTO);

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
     * {@code GET  /infos-bancaires-histos} : get all the infosBancairesHistos.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of infosBancairesHistos in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<InfosBancairesHistoDTO>>> getAllInfosBancairesHistos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request
    ) {
        LOG.debug("REST request to get a page of InfosBancairesHistos");
        return infosBancairesHistoService
            .countAll()
            .zipWith(infosBancairesHistoService.findAll(pageable).collectList())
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
     * {@code GET  /infos-bancaires-histos/:id} : get the "id" infosBancairesHisto.
     *
     * @param id the id of the infosBancairesHistoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the infosBancairesHistoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<InfosBancairesHistoDTO>> getInfosBancairesHisto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get InfosBancairesHisto : {}", id);
        Mono<InfosBancairesHistoDTO> infosBancairesHistoDTO = infosBancairesHistoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(infosBancairesHistoDTO);
    }

    /**
     * {@code DELETE  /infos-bancaires-histos/:id} : delete the "id" infosBancairesHisto.
     *
     * @param id the id of the infosBancairesHistoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteInfosBancairesHisto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete InfosBancairesHisto : {}", id);
        return infosBancairesHistoService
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
