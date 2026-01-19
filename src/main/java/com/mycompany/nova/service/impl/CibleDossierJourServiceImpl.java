package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.CibleDossierJourRepository;
import com.mycompany.nova.service.CibleDossierJourService;
import com.mycompany.nova.service.dto.CibleDossierJourDTO;
import com.mycompany.nova.service.mapper.CibleDossierJourMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.CibleDossierJour}.
 */
@Service
@Transactional
public class CibleDossierJourServiceImpl implements CibleDossierJourService {

    private static final Logger LOG = LoggerFactory.getLogger(CibleDossierJourServiceImpl.class);

    private final CibleDossierJourRepository cibleDossierJourRepository;

    private final CibleDossierJourMapper cibleDossierJourMapper;

    public CibleDossierJourServiceImpl(
        CibleDossierJourRepository cibleDossierJourRepository,
        CibleDossierJourMapper cibleDossierJourMapper
    ) {
        this.cibleDossierJourRepository = cibleDossierJourRepository;
        this.cibleDossierJourMapper = cibleDossierJourMapper;
    }

    @Override
    public Mono<CibleDossierJourDTO> save(CibleDossierJourDTO cibleDossierJourDTO) {
        LOG.debug("Request to save CibleDossierJour : {}", cibleDossierJourDTO);
        return cibleDossierJourRepository.save(cibleDossierJourMapper.toEntity(cibleDossierJourDTO)).map(cibleDossierJourMapper::toDto);
    }

    @Override
    public Mono<CibleDossierJourDTO> update(CibleDossierJourDTO cibleDossierJourDTO) {
        LOG.debug("Request to update CibleDossierJour : {}", cibleDossierJourDTO);
        return cibleDossierJourRepository.save(cibleDossierJourMapper.toEntity(cibleDossierJourDTO)).map(cibleDossierJourMapper::toDto);
    }

    @Override
    public Mono<CibleDossierJourDTO> partialUpdate(CibleDossierJourDTO cibleDossierJourDTO) {
        LOG.debug("Request to partially update CibleDossierJour : {}", cibleDossierJourDTO);

        return cibleDossierJourRepository
            .findById(cibleDossierJourDTO.getId())
            .map(existingCibleDossierJour -> {
                cibleDossierJourMapper.partialUpdate(existingCibleDossierJour, cibleDossierJourDTO);

                return existingCibleDossierJour;
            })
            .flatMap(cibleDossierJourRepository::save)
            .map(cibleDossierJourMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<CibleDossierJourDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all CibleDossierJours");
        return cibleDossierJourRepository.findAllBy(pageable).map(cibleDossierJourMapper::toDto);
    }

    public Mono<Long> countAll() {
        return cibleDossierJourRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<CibleDossierJourDTO> findOne(Long id) {
        LOG.debug("Request to get CibleDossierJour : {}", id);
        return cibleDossierJourRepository.findById(id).map(cibleDossierJourMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete CibleDossierJour : {}", id);
        return cibleDossierJourRepository.deleteById(id);
    }
}
