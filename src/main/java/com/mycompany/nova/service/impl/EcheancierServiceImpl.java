package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.EcheancierRepository;
import com.mycompany.nova.service.EcheancierService;
import com.mycompany.nova.service.dto.EcheancierDTO;
import com.mycompany.nova.service.mapper.EcheancierMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.Echeancier}.
 */
@Service
@Transactional
public class EcheancierServiceImpl implements EcheancierService {

    private static final Logger LOG = LoggerFactory.getLogger(EcheancierServiceImpl.class);

    private final EcheancierRepository echeancierRepository;

    private final EcheancierMapper echeancierMapper;

    public EcheancierServiceImpl(EcheancierRepository echeancierRepository, EcheancierMapper echeancierMapper) {
        this.echeancierRepository = echeancierRepository;
        this.echeancierMapper = echeancierMapper;
    }

    @Override
    public Mono<EcheancierDTO> save(EcheancierDTO echeancierDTO) {
        LOG.debug("Request to save Echeancier : {}", echeancierDTO);
        return echeancierRepository.save(echeancierMapper.toEntity(echeancierDTO)).map(echeancierMapper::toDto);
    }

    @Override
    public Mono<EcheancierDTO> update(EcheancierDTO echeancierDTO) {
        LOG.debug("Request to update Echeancier : {}", echeancierDTO);
        return echeancierRepository.save(echeancierMapper.toEntity(echeancierDTO)).map(echeancierMapper::toDto);
    }

    @Override
    public Mono<EcheancierDTO> partialUpdate(EcheancierDTO echeancierDTO) {
        LOG.debug("Request to partially update Echeancier : {}", echeancierDTO);

        return echeancierRepository
            .findById(echeancierDTO.getId())
            .map(existingEcheancier -> {
                echeancierMapper.partialUpdate(existingEcheancier, echeancierDTO);

                return existingEcheancier;
            })
            .flatMap(echeancierRepository::save)
            .map(echeancierMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<EcheancierDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Echeanciers");
        return echeancierRepository.findAllBy(pageable).map(echeancierMapper::toDto);
    }

    public Mono<Long> countAll() {
        return echeancierRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<EcheancierDTO> findOne(Long id) {
        LOG.debug("Request to get Echeancier : {}", id);
        return echeancierRepository.findById(id).map(echeancierMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete Echeancier : {}", id);
        return echeancierRepository.deleteById(id);
    }
}
