package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.DossierRepository;
import com.mycompany.nova.service.DossierService;
import com.mycompany.nova.service.dto.DossierDTO;
import com.mycompany.nova.service.mapper.DossierMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.Dossier}.
 */
@Service
@Transactional
public class DossierServiceImpl implements DossierService {

    private static final Logger LOG = LoggerFactory.getLogger(DossierServiceImpl.class);

    private final DossierRepository dossierRepository;

    private final DossierMapper dossierMapper;

    public DossierServiceImpl(DossierRepository dossierRepository, DossierMapper dossierMapper) {
        this.dossierRepository = dossierRepository;
        this.dossierMapper = dossierMapper;
    }

    @Override
    public Mono<DossierDTO> save(DossierDTO dossierDTO) {
        LOG.debug("Request to save Dossier : {}", dossierDTO);
        return dossierRepository.save(dossierMapper.toEntity(dossierDTO)).map(dossierMapper::toDto);
    }

    @Override
    public Mono<DossierDTO> update(DossierDTO dossierDTO) {
        LOG.debug("Request to update Dossier : {}", dossierDTO);
        return dossierRepository.save(dossierMapper.toEntity(dossierDTO)).map(dossierMapper::toDto);
    }

    @Override
    public Mono<DossierDTO> partialUpdate(DossierDTO dossierDTO) {
        LOG.debug("Request to partially update Dossier : {}", dossierDTO);

        return dossierRepository
            .findById(dossierDTO.getId())
            .map(existingDossier -> {
                dossierMapper.partialUpdate(existingDossier, dossierDTO);

                return existingDossier;
            })
            .flatMap(dossierRepository::save)
            .map(dossierMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<DossierDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Dossiers");
        return dossierRepository.findAllBy(pageable).map(dossierMapper::toDto);
    }

    public Mono<Long> countAll() {
        return dossierRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<DossierDTO> findOne(Long id) {
        LOG.debug("Request to get Dossier : {}", id);
        return dossierRepository.findById(id).map(dossierMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete Dossier : {}", id);
        return dossierRepository.deleteById(id);
    }
}
