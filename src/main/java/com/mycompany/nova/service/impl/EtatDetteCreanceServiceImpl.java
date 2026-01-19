package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.EtatDetteCreanceRepository;
import com.mycompany.nova.service.EtatDetteCreanceService;
import com.mycompany.nova.service.dto.EtatDetteCreanceDTO;
import com.mycompany.nova.service.mapper.EtatDetteCreanceMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.EtatDetteCreance}.
 */
@Service
@Transactional
public class EtatDetteCreanceServiceImpl implements EtatDetteCreanceService {

    private static final Logger LOG = LoggerFactory.getLogger(EtatDetteCreanceServiceImpl.class);

    private final EtatDetteCreanceRepository etatDetteCreanceRepository;

    private final EtatDetteCreanceMapper etatDetteCreanceMapper;

    public EtatDetteCreanceServiceImpl(
        EtatDetteCreanceRepository etatDetteCreanceRepository,
        EtatDetteCreanceMapper etatDetteCreanceMapper
    ) {
        this.etatDetteCreanceRepository = etatDetteCreanceRepository;
        this.etatDetteCreanceMapper = etatDetteCreanceMapper;
    }

    @Override
    public Mono<EtatDetteCreanceDTO> save(EtatDetteCreanceDTO etatDetteCreanceDTO) {
        LOG.debug("Request to save EtatDetteCreance : {}", etatDetteCreanceDTO);
        return etatDetteCreanceRepository.save(etatDetteCreanceMapper.toEntity(etatDetteCreanceDTO)).map(etatDetteCreanceMapper::toDto);
    }

    @Override
    public Mono<EtatDetteCreanceDTO> update(EtatDetteCreanceDTO etatDetteCreanceDTO) {
        LOG.debug("Request to update EtatDetteCreance : {}", etatDetteCreanceDTO);
        return etatDetteCreanceRepository.save(etatDetteCreanceMapper.toEntity(etatDetteCreanceDTO)).map(etatDetteCreanceMapper::toDto);
    }

    @Override
    public Mono<EtatDetteCreanceDTO> partialUpdate(EtatDetteCreanceDTO etatDetteCreanceDTO) {
        LOG.debug("Request to partially update EtatDetteCreance : {}", etatDetteCreanceDTO);

        return etatDetteCreanceRepository
            .findById(etatDetteCreanceDTO.getId())
            .map(existingEtatDetteCreance -> {
                etatDetteCreanceMapper.partialUpdate(existingEtatDetteCreance, etatDetteCreanceDTO);

                return existingEtatDetteCreance;
            })
            .flatMap(etatDetteCreanceRepository::save)
            .map(etatDetteCreanceMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<EtatDetteCreanceDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all EtatDetteCreances");
        return etatDetteCreanceRepository.findAllBy(pageable).map(etatDetteCreanceMapper::toDto);
    }

    public Mono<Long> countAll() {
        return etatDetteCreanceRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<EtatDetteCreanceDTO> findOne(Long id) {
        LOG.debug("Request to get EtatDetteCreance : {}", id);
        return etatDetteCreanceRepository.findById(id).map(etatDetteCreanceMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete EtatDetteCreance : {}", id);
        return etatDetteCreanceRepository.deleteById(id);
    }
}
