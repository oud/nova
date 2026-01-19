package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.HistoriqueActionRepository;
import com.mycompany.nova.service.HistoriqueActionService;
import com.mycompany.nova.service.dto.HistoriqueActionDTO;
import com.mycompany.nova.service.mapper.HistoriqueActionMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.HistoriqueAction}.
 */
@Service
@Transactional
public class HistoriqueActionServiceImpl implements HistoriqueActionService {

    private static final Logger LOG = LoggerFactory.getLogger(HistoriqueActionServiceImpl.class);

    private final HistoriqueActionRepository historiqueActionRepository;

    private final HistoriqueActionMapper historiqueActionMapper;

    public HistoriqueActionServiceImpl(
        HistoriqueActionRepository historiqueActionRepository,
        HistoriqueActionMapper historiqueActionMapper
    ) {
        this.historiqueActionRepository = historiqueActionRepository;
        this.historiqueActionMapper = historiqueActionMapper;
    }

    @Override
    public Mono<HistoriqueActionDTO> save(HistoriqueActionDTO historiqueActionDTO) {
        LOG.debug("Request to save HistoriqueAction : {}", historiqueActionDTO);
        return historiqueActionRepository.save(historiqueActionMapper.toEntity(historiqueActionDTO)).map(historiqueActionMapper::toDto);
    }

    @Override
    public Mono<HistoriqueActionDTO> update(HistoriqueActionDTO historiqueActionDTO) {
        LOG.debug("Request to update HistoriqueAction : {}", historiqueActionDTO);
        return historiqueActionRepository.save(historiqueActionMapper.toEntity(historiqueActionDTO)).map(historiqueActionMapper::toDto);
    }

    @Override
    public Mono<HistoriqueActionDTO> partialUpdate(HistoriqueActionDTO historiqueActionDTO) {
        LOG.debug("Request to partially update HistoriqueAction : {}", historiqueActionDTO);

        return historiqueActionRepository
            .findById(historiqueActionDTO.getId())
            .map(existingHistoriqueAction -> {
                historiqueActionMapper.partialUpdate(existingHistoriqueAction, historiqueActionDTO);

                return existingHistoriqueAction;
            })
            .flatMap(historiqueActionRepository::save)
            .map(historiqueActionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<HistoriqueActionDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all HistoriqueActions");
        return historiqueActionRepository.findAllBy(pageable).map(historiqueActionMapper::toDto);
    }

    public Mono<Long> countAll() {
        return historiqueActionRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<HistoriqueActionDTO> findOne(Long id) {
        LOG.debug("Request to get HistoriqueAction : {}", id);
        return historiqueActionRepository.findById(id).map(historiqueActionMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete HistoriqueAction : {}", id);
        return historiqueActionRepository.deleteById(id);
    }
}
