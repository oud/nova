package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.StatutProcedureRepository;
import com.mycompany.nova.service.StatutProcedureService;
import com.mycompany.nova.service.dto.StatutProcedureDTO;
import com.mycompany.nova.service.mapper.StatutProcedureMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.StatutProcedure}.
 */
@Service
@Transactional
public class StatutProcedureServiceImpl implements StatutProcedureService {

    private static final Logger LOG = LoggerFactory.getLogger(StatutProcedureServiceImpl.class);

    private final StatutProcedureRepository statutProcedureRepository;

    private final StatutProcedureMapper statutProcedureMapper;

    public StatutProcedureServiceImpl(StatutProcedureRepository statutProcedureRepository, StatutProcedureMapper statutProcedureMapper) {
        this.statutProcedureRepository = statutProcedureRepository;
        this.statutProcedureMapper = statutProcedureMapper;
    }

    @Override
    public Mono<StatutProcedureDTO> save(StatutProcedureDTO statutProcedureDTO) {
        LOG.debug("Request to save StatutProcedure : {}", statutProcedureDTO);
        return statutProcedureRepository.save(statutProcedureMapper.toEntity(statutProcedureDTO)).map(statutProcedureMapper::toDto);
    }

    @Override
    public Mono<StatutProcedureDTO> update(StatutProcedureDTO statutProcedureDTO) {
        LOG.debug("Request to update StatutProcedure : {}", statutProcedureDTO);
        return statutProcedureRepository.save(statutProcedureMapper.toEntity(statutProcedureDTO)).map(statutProcedureMapper::toDto);
    }

    @Override
    public Mono<StatutProcedureDTO> partialUpdate(StatutProcedureDTO statutProcedureDTO) {
        LOG.debug("Request to partially update StatutProcedure : {}", statutProcedureDTO);

        return statutProcedureRepository
            .findById(statutProcedureDTO.getId())
            .map(existingStatutProcedure -> {
                statutProcedureMapper.partialUpdate(existingStatutProcedure, statutProcedureDTO);

                return existingStatutProcedure;
            })
            .flatMap(statutProcedureRepository::save)
            .map(statutProcedureMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<StatutProcedureDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all StatutProcedures");
        return statutProcedureRepository.findAllBy(pageable).map(statutProcedureMapper::toDto);
    }

    public Mono<Long> countAll() {
        return statutProcedureRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<StatutProcedureDTO> findOne(Long id) {
        LOG.debug("Request to get StatutProcedure : {}", id);
        return statutProcedureRepository.findById(id).map(statutProcedureMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete StatutProcedure : {}", id);
        return statutProcedureRepository.deleteById(id);
    }
}
