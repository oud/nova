package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.EtatDetteMoisRepository;
import com.mycompany.nova.service.EtatDetteMoisService;
import com.mycompany.nova.service.dto.EtatDetteMoisDTO;
import com.mycompany.nova.service.mapper.EtatDetteMoisMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.EtatDetteMois}.
 */
@Service
@Transactional
public class EtatDetteMoisServiceImpl implements EtatDetteMoisService {

    private static final Logger LOG = LoggerFactory.getLogger(EtatDetteMoisServiceImpl.class);

    private final EtatDetteMoisRepository etatDetteMoisRepository;

    private final EtatDetteMoisMapper etatDetteMoisMapper;

    public EtatDetteMoisServiceImpl(EtatDetteMoisRepository etatDetteMoisRepository, EtatDetteMoisMapper etatDetteMoisMapper) {
        this.etatDetteMoisRepository = etatDetteMoisRepository;
        this.etatDetteMoisMapper = etatDetteMoisMapper;
    }

    @Override
    public Mono<EtatDetteMoisDTO> save(EtatDetteMoisDTO etatDetteMoisDTO) {
        LOG.debug("Request to save EtatDetteMois : {}", etatDetteMoisDTO);
        return etatDetteMoisRepository.save(etatDetteMoisMapper.toEntity(etatDetteMoisDTO)).map(etatDetteMoisMapper::toDto);
    }

    @Override
    public Mono<EtatDetteMoisDTO> update(EtatDetteMoisDTO etatDetteMoisDTO) {
        LOG.debug("Request to update EtatDetteMois : {}", etatDetteMoisDTO);
        return etatDetteMoisRepository.save(etatDetteMoisMapper.toEntity(etatDetteMoisDTO)).map(etatDetteMoisMapper::toDto);
    }

    @Override
    public Mono<EtatDetteMoisDTO> partialUpdate(EtatDetteMoisDTO etatDetteMoisDTO) {
        LOG.debug("Request to partially update EtatDetteMois : {}", etatDetteMoisDTO);

        return etatDetteMoisRepository
            .findById(etatDetteMoisDTO.getId())
            .map(existingEtatDetteMois -> {
                etatDetteMoisMapper.partialUpdate(existingEtatDetteMois, etatDetteMoisDTO);

                return existingEtatDetteMois;
            })
            .flatMap(etatDetteMoisRepository::save)
            .map(etatDetteMoisMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<EtatDetteMoisDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all EtatDetteMois");
        return etatDetteMoisRepository.findAllBy(pageable).map(etatDetteMoisMapper::toDto);
    }

    public Mono<Long> countAll() {
        return etatDetteMoisRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<EtatDetteMoisDTO> findOne(Long id) {
        LOG.debug("Request to get EtatDetteMois : {}", id);
        return etatDetteMoisRepository.findById(id).map(etatDetteMoisMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete EtatDetteMois : {}", id);
        return etatDetteMoisRepository.deleteById(id);
    }
}
