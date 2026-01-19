package com.mycompany.nova.web.rest;

import com.mycompany.nova.repository.VerificationRepository;
import com.mycompany.nova.service.VerificationService;
import com.mycompany.nova.service.dto.VerificationDTO;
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
 * REST controller for managing {@link com.mycompany.nova.domain.Verification}.
 */
@RestController
@RequestMapping("/api/verifications")
public class VerificationResource {

    private static final Logger LOG = LoggerFactory.getLogger(VerificationResource.class);

    private static final String ENTITY_NAME = "verification";

    @Value("${jhipster.clientApp.name:nova}")
    private String applicationName;

    private final VerificationService verificationService;

    private final VerificationRepository verificationRepository;

    public VerificationResource(VerificationService verificationService, VerificationRepository verificationRepository) {
        this.verificationService = verificationService;
        this.verificationRepository = verificationRepository;
    }

    /**
     * {@code POST  /verifications} : Create a new verification.
     *
     * @param verificationDTO the verificationDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new verificationDTO, or with status {@code 400 (Bad Request)} if the verification has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public Mono<ResponseEntity<VerificationDTO>> createVerification(@RequestBody VerificationDTO verificationDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save Verification : {}", verificationDTO);
        if (verificationDTO.getId() != null) {
            throw new BadRequestAlertException("A new verification cannot already have an ID", ENTITY_NAME, "idexists");
        }
        return verificationService
            .save(verificationDTO)
            .map(result -> {
                try {
                    return ResponseEntity.created(new URI("/api/verifications/" + result.getId()))
                        .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                        .body(result);
                } catch (URISyntaxException e) {
                    throw new RuntimeException(e);
                }
            });
    }

    /**
     * {@code PUT  /verifications/:id} : Updates an existing verification.
     *
     * @param id the id of the verificationDTO to save.
     * @param verificationDTO the verificationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated verificationDTO,
     * or with status {@code 400 (Bad Request)} if the verificationDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the verificationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public Mono<ResponseEntity<VerificationDTO>> updateVerification(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody VerificationDTO verificationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Verification : {}, {}", id, verificationDTO);
        if (verificationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, verificationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return verificationRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                return verificationService
                    .update(verificationDTO)
                    .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                    .map(result ->
                        ResponseEntity.ok()
                            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, result.getId().toString()))
                            .body(result)
                    );
            });
    }

    /**
     * {@code PATCH  /verifications/:id} : Partial updates given fields of an existing verification, field will ignore if it is null
     *
     * @param id the id of the verificationDTO to save.
     * @param verificationDTO the verificationDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated verificationDTO,
     * or with status {@code 400 (Bad Request)} if the verificationDTO is not valid,
     * or with status {@code 404 (Not Found)} if the verificationDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the verificationDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public Mono<ResponseEntity<VerificationDTO>> partialUpdateVerification(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody VerificationDTO verificationDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Verification partially : {}, {}", id, verificationDTO);
        if (verificationDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, verificationDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        return verificationRepository
            .existsById(id)
            .flatMap(exists -> {
                if (!exists) {
                    return Mono.error(new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound"));
                }

                Mono<VerificationDTO> result = verificationService.partialUpdate(verificationDTO);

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
     * {@code GET  /verifications} : get all the verifications.
     *
     * @param pageable the pagination information.
     * @param request a {@link ServerHttpRequest} request.
     * @param filter the filter of the request.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of verifications in body.
     */
    @GetMapping(value = "", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<List<VerificationDTO>>> getAllVerifications(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        ServerHttpRequest request,
        @RequestParam(name = "filter", required = false) String filter
    ) {
        if ("dossier-is-null".equals(filter)) {
            LOG.debug("REST request to get all Verifications where dossier is null");
            return verificationService.findAllWhereDossierIsNull().collectList().map(ResponseEntity::ok);
        }
        LOG.debug("REST request to get a page of Verifications");
        return verificationService
            .countAll()
            .zipWith(verificationService.findAll(pageable).collectList())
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
     * {@code GET  /verifications/:id} : get the "id" verification.
     *
     * @param id the id of the verificationDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the verificationDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public Mono<ResponseEntity<VerificationDTO>> getVerification(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Verification : {}", id);
        Mono<VerificationDTO> verificationDTO = verificationService.findOne(id);
        return ResponseUtil.wrapOrNotFound(verificationDTO);
    }

    /**
     * {@code DELETE  /verifications/:id} : delete the "id" verification.
     *
     * @param id the id of the verificationDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteVerification(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Verification : {}", id);
        return verificationService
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
