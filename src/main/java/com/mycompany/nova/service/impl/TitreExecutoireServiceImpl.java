package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.TitreExecutoireRepository;
import com.mycompany.nova.service.TitreExecutoireService;
import com.mycompany.nova.service.dto.TitreExecutoireDTO;
import com.mycompany.nova.service.mapper.TitreExecutoireMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.TitreExecutoire}.
 */
@Service
@Transactional
public class TitreExecutoireServiceImpl implements TitreExecutoireService {

    private static final Logger LOG = LoggerFactory.getLogger(TitreExecutoireServiceImpl.class);

    private final TitreExecutoireRepository titreExecutoireRepository;

    private final TitreExecutoireMapper titreExecutoireMapper;

    public TitreExecutoireServiceImpl(TitreExecutoireRepository titreExecutoireRepository, TitreExecutoireMapper titreExecutoireMapper) {
        this.titreExecutoireRepository = titreExecutoireRepository;
        this.titreExecutoireMapper = titreExecutoireMapper;
    }

    @Override
    public Mono<TitreExecutoireDTO> save(TitreExecutoireDTO titreExecutoireDTO) {
        LOG.debug("Request to save TitreExecutoire : {}", titreExecutoireDTO);
        return titreExecutoireRepository.save(titreExecutoireMapper.toEntity(titreExecutoireDTO)).map(titreExecutoireMapper::toDto);
    }

    @Override
    public Mono<TitreExecutoireDTO> update(TitreExecutoireDTO titreExecutoireDTO) {
        LOG.debug("Request to update TitreExecutoire : {}", titreExecutoireDTO);
        return titreExecutoireRepository.save(titreExecutoireMapper.toEntity(titreExecutoireDTO)).map(titreExecutoireMapper::toDto);
    }

    @Override
    public Mono<TitreExecutoireDTO> partialUpdate(TitreExecutoireDTO titreExecutoireDTO) {
        LOG.debug("Request to partially update TitreExecutoire : {}", titreExecutoireDTO);

        return titreExecutoireRepository
            .findById(titreExecutoireDTO.getId())
            .map(existingTitreExecutoire -> {
                titreExecutoireMapper.partialUpdate(existingTitreExecutoire, titreExecutoireDTO);

                return existingTitreExecutoire;
            })
            .flatMap(titreExecutoireRepository::save)
            .map(titreExecutoireMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<TitreExecutoireDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all TitreExecutoires");
        return titreExecutoireRepository.findAllBy(pageable).map(titreExecutoireMapper::toDto);
    }

    public Mono<Long> countAll() {
        return titreExecutoireRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<TitreExecutoireDTO> findOne(Long id) {
        LOG.debug("Request to get TitreExecutoire : {}", id);
        return titreExecutoireRepository.findById(id).map(titreExecutoireMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete TitreExecutoire : {}", id);
        return titreExecutoireRepository.deleteById(id);
    }
}
