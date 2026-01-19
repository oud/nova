package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.EcheancierMoisRepository;
import com.mycompany.nova.service.EcheancierMoisService;
import com.mycompany.nova.service.dto.EcheancierMoisDTO;
import com.mycompany.nova.service.mapper.EcheancierMoisMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.EcheancierMois}.
 */
@Service
@Transactional
public class EcheancierMoisServiceImpl implements EcheancierMoisService {

    private static final Logger LOG = LoggerFactory.getLogger(EcheancierMoisServiceImpl.class);

    private final EcheancierMoisRepository echeancierMoisRepository;

    private final EcheancierMoisMapper echeancierMoisMapper;

    public EcheancierMoisServiceImpl(EcheancierMoisRepository echeancierMoisRepository, EcheancierMoisMapper echeancierMoisMapper) {
        this.echeancierMoisRepository = echeancierMoisRepository;
        this.echeancierMoisMapper = echeancierMoisMapper;
    }

    @Override
    public Mono<EcheancierMoisDTO> save(EcheancierMoisDTO echeancierMoisDTO) {
        LOG.debug("Request to save EcheancierMois : {}", echeancierMoisDTO);
        return echeancierMoisRepository.save(echeancierMoisMapper.toEntity(echeancierMoisDTO)).map(echeancierMoisMapper::toDto);
    }

    @Override
    public Mono<EcheancierMoisDTO> update(EcheancierMoisDTO echeancierMoisDTO) {
        LOG.debug("Request to update EcheancierMois : {}", echeancierMoisDTO);
        return echeancierMoisRepository.save(echeancierMoisMapper.toEntity(echeancierMoisDTO)).map(echeancierMoisMapper::toDto);
    }

    @Override
    public Mono<EcheancierMoisDTO> partialUpdate(EcheancierMoisDTO echeancierMoisDTO) {
        LOG.debug("Request to partially update EcheancierMois : {}", echeancierMoisDTO);

        return echeancierMoisRepository
            .findById(echeancierMoisDTO.getId())
            .map(existingEcheancierMois -> {
                echeancierMoisMapper.partialUpdate(existingEcheancierMois, echeancierMoisDTO);

                return existingEcheancierMois;
            })
            .flatMap(echeancierMoisRepository::save)
            .map(echeancierMoisMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<EcheancierMoisDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all EcheancierMois");
        return echeancierMoisRepository.findAllBy(pageable).map(echeancierMoisMapper::toDto);
    }

    public Mono<Long> countAll() {
        return echeancierMoisRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<EcheancierMoisDTO> findOne(Long id) {
        LOG.debug("Request to get EcheancierMois : {}", id);
        return echeancierMoisRepository.findById(id).map(echeancierMoisMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete EcheancierMois : {}", id);
        return echeancierMoisRepository.deleteById(id);
    }
}
