package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.DemarcheRepository;
import com.mycompany.nova.service.DemarcheService;
import com.mycompany.nova.service.dto.DemarcheDTO;
import com.mycompany.nova.service.mapper.DemarcheMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.Demarche}.
 */
@Service
@Transactional
public class DemarcheServiceImpl implements DemarcheService {

    private static final Logger LOG = LoggerFactory.getLogger(DemarcheServiceImpl.class);

    private final DemarcheRepository demarcheRepository;

    private final DemarcheMapper demarcheMapper;

    public DemarcheServiceImpl(DemarcheRepository demarcheRepository, DemarcheMapper demarcheMapper) {
        this.demarcheRepository = demarcheRepository;
        this.demarcheMapper = demarcheMapper;
    }

    @Override
    public Mono<DemarcheDTO> save(DemarcheDTO demarcheDTO) {
        LOG.debug("Request to save Demarche : {}", demarcheDTO);
        return demarcheRepository.save(demarcheMapper.toEntity(demarcheDTO)).map(demarcheMapper::toDto);
    }

    @Override
    public Mono<DemarcheDTO> update(DemarcheDTO demarcheDTO) {
        LOG.debug("Request to update Demarche : {}", demarcheDTO);
        return demarcheRepository.save(demarcheMapper.toEntity(demarcheDTO)).map(demarcheMapper::toDto);
    }

    @Override
    public Mono<DemarcheDTO> partialUpdate(DemarcheDTO demarcheDTO) {
        LOG.debug("Request to partially update Demarche : {}", demarcheDTO);

        return demarcheRepository
            .findById(demarcheDTO.getId())
            .map(existingDemarche -> {
                demarcheMapper.partialUpdate(existingDemarche, demarcheDTO);

                return existingDemarche;
            })
            .flatMap(demarcheRepository::save)
            .map(demarcheMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<DemarcheDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Demarches");
        return demarcheRepository.findAllBy(pageable).map(demarcheMapper::toDto);
    }

    public Mono<Long> countAll() {
        return demarcheRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<DemarcheDTO> findOne(Long id) {
        LOG.debug("Request to get Demarche : {}", id);
        return demarcheRepository.findById(id).map(demarcheMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete Demarche : {}", id);
        return demarcheRepository.deleteById(id);
    }
}
