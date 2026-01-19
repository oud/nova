package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.PenaliteRepository;
import com.mycompany.nova.service.PenaliteService;
import com.mycompany.nova.service.dto.PenaliteDTO;
import com.mycompany.nova.service.mapper.PenaliteMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.Penalite}.
 */
@Service
@Transactional
public class PenaliteServiceImpl implements PenaliteService {

    private static final Logger LOG = LoggerFactory.getLogger(PenaliteServiceImpl.class);

    private final PenaliteRepository penaliteRepository;

    private final PenaliteMapper penaliteMapper;

    public PenaliteServiceImpl(PenaliteRepository penaliteRepository, PenaliteMapper penaliteMapper) {
        this.penaliteRepository = penaliteRepository;
        this.penaliteMapper = penaliteMapper;
    }

    @Override
    public Mono<PenaliteDTO> save(PenaliteDTO penaliteDTO) {
        LOG.debug("Request to save Penalite : {}", penaliteDTO);
        return penaliteRepository.save(penaliteMapper.toEntity(penaliteDTO)).map(penaliteMapper::toDto);
    }

    @Override
    public Mono<PenaliteDTO> update(PenaliteDTO penaliteDTO) {
        LOG.debug("Request to update Penalite : {}", penaliteDTO);
        return penaliteRepository.save(penaliteMapper.toEntity(penaliteDTO)).map(penaliteMapper::toDto);
    }

    @Override
    public Mono<PenaliteDTO> partialUpdate(PenaliteDTO penaliteDTO) {
        LOG.debug("Request to partially update Penalite : {}", penaliteDTO);

        return penaliteRepository
            .findById(penaliteDTO.getId())
            .map(existingPenalite -> {
                penaliteMapper.partialUpdate(existingPenalite, penaliteDTO);

                return existingPenalite;
            })
            .flatMap(penaliteRepository::save)
            .map(penaliteMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<PenaliteDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Penalites");
        return penaliteRepository.findAllBy(pageable).map(penaliteMapper::toDto);
    }

    public Mono<Long> countAll() {
        return penaliteRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<PenaliteDTO> findOne(Long id) {
        LOG.debug("Request to get Penalite : {}", id);
        return penaliteRepository.findById(id).map(penaliteMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete Penalite : {}", id);
        return penaliteRepository.deleteById(id);
    }
}
