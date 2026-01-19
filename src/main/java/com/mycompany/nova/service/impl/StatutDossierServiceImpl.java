package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.StatutDossierRepository;
import com.mycompany.nova.service.StatutDossierService;
import com.mycompany.nova.service.dto.StatutDossierDTO;
import com.mycompany.nova.service.mapper.StatutDossierMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.StatutDossier}.
 */
@Service
@Transactional
public class StatutDossierServiceImpl implements StatutDossierService {

    private static final Logger LOG = LoggerFactory.getLogger(StatutDossierServiceImpl.class);

    private final StatutDossierRepository statutDossierRepository;

    private final StatutDossierMapper statutDossierMapper;

    public StatutDossierServiceImpl(StatutDossierRepository statutDossierRepository, StatutDossierMapper statutDossierMapper) {
        this.statutDossierRepository = statutDossierRepository;
        this.statutDossierMapper = statutDossierMapper;
    }

    @Override
    public Mono<StatutDossierDTO> save(StatutDossierDTO statutDossierDTO) {
        LOG.debug("Request to save StatutDossier : {}", statutDossierDTO);
        return statutDossierRepository.save(statutDossierMapper.toEntity(statutDossierDTO)).map(statutDossierMapper::toDto);
    }

    @Override
    public Mono<StatutDossierDTO> update(StatutDossierDTO statutDossierDTO) {
        LOG.debug("Request to update StatutDossier : {}", statutDossierDTO);
        return statutDossierRepository.save(statutDossierMapper.toEntity(statutDossierDTO)).map(statutDossierMapper::toDto);
    }

    @Override
    public Mono<StatutDossierDTO> partialUpdate(StatutDossierDTO statutDossierDTO) {
        LOG.debug("Request to partially update StatutDossier : {}", statutDossierDTO);

        return statutDossierRepository
            .findById(statutDossierDTO.getId())
            .map(existingStatutDossier -> {
                statutDossierMapper.partialUpdate(existingStatutDossier, statutDossierDTO);

                return existingStatutDossier;
            })
            .flatMap(statutDossierRepository::save)
            .map(statutDossierMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<StatutDossierDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all StatutDossiers");
        return statutDossierRepository.findAllBy(pageable).map(statutDossierMapper::toDto);
    }

    public Mono<Long> countAll() {
        return statutDossierRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<StatutDossierDTO> findOne(Long id) {
        LOG.debug("Request to get StatutDossier : {}", id);
        return statutDossierRepository.findById(id).map(statutDossierMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete StatutDossier : {}", id);
        return statutDossierRepository.deleteById(id);
    }
}
