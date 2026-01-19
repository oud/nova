package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.ProcedureRepository;
import com.mycompany.nova.service.ProcedureService;
import com.mycompany.nova.service.dto.ProcedureDTO;
import com.mycompany.nova.service.mapper.ProcedureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.Procedure}.
 */
@Service
@Transactional
public class ProcedureServiceImpl implements ProcedureService {

    private static final Logger LOG = LoggerFactory.getLogger(ProcedureServiceImpl.class);

    private final ProcedureRepository procedureRepository;

    private final ProcedureMapper procedureMapper;

    public ProcedureServiceImpl(ProcedureRepository procedureRepository, ProcedureMapper procedureMapper) {
        this.procedureRepository = procedureRepository;
        this.procedureMapper = procedureMapper;
    }

    @Override
    public Mono<ProcedureDTO> save(ProcedureDTO procedureDTO) {
        LOG.debug("Request to save Procedure : {}", procedureDTO);
        return procedureRepository.save(procedureMapper.toEntity(procedureDTO)).map(procedureMapper::toDto);
    }

    @Override
    public Mono<ProcedureDTO> update(ProcedureDTO procedureDTO) {
        LOG.debug("Request to update Procedure : {}", procedureDTO);
        return procedureRepository.save(procedureMapper.toEntity(procedureDTO)).map(procedureMapper::toDto);
    }

    @Override
    public Mono<ProcedureDTO> partialUpdate(ProcedureDTO procedureDTO) {
        LOG.debug("Request to partially update Procedure : {}", procedureDTO);

        return procedureRepository
            .findById(procedureDTO.getId())
            .map(existingProcedure -> {
                procedureMapper.partialUpdate(existingProcedure, procedureDTO);

                return existingProcedure;
            })
            .flatMap(procedureRepository::save)
            .map(procedureMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<ProcedureDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Procedures");
        return procedureRepository.findAllBy(pageable).map(procedureMapper::toDto);
    }

    public Mono<Long> countAll() {
        return procedureRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<ProcedureDTO> findOne(Long id) {
        LOG.debug("Request to get Procedure : {}", id);
        return procedureRepository.findById(id).map(procedureMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete Procedure : {}", id);
        return procedureRepository.deleteById(id);
    }
}
