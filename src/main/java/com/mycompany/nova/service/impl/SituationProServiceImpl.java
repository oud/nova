package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.SituationProRepository;
import com.mycompany.nova.service.SituationProService;
import com.mycompany.nova.service.dto.SituationProDTO;
import com.mycompany.nova.service.mapper.SituationProMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.SituationPro}.
 */
@Service
@Transactional
public class SituationProServiceImpl implements SituationProService {

    private static final Logger LOG = LoggerFactory.getLogger(SituationProServiceImpl.class);

    private final SituationProRepository situationProRepository;

    private final SituationProMapper situationProMapper;

    public SituationProServiceImpl(SituationProRepository situationProRepository, SituationProMapper situationProMapper) {
        this.situationProRepository = situationProRepository;
        this.situationProMapper = situationProMapper;
    }

    @Override
    public Mono<SituationProDTO> save(SituationProDTO situationProDTO) {
        LOG.debug("Request to save SituationPro : {}", situationProDTO);
        return situationProRepository.save(situationProMapper.toEntity(situationProDTO)).map(situationProMapper::toDto);
    }

    @Override
    public Mono<SituationProDTO> update(SituationProDTO situationProDTO) {
        LOG.debug("Request to update SituationPro : {}", situationProDTO);
        return situationProRepository.save(situationProMapper.toEntity(situationProDTO)).map(situationProMapper::toDto);
    }

    @Override
    public Mono<SituationProDTO> partialUpdate(SituationProDTO situationProDTO) {
        LOG.debug("Request to partially update SituationPro : {}", situationProDTO);

        return situationProRepository
            .findById(situationProDTO.getId())
            .map(existingSituationPro -> {
                situationProMapper.partialUpdate(existingSituationPro, situationProDTO);

                return existingSituationPro;
            })
            .flatMap(situationProRepository::save)
            .map(situationProMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<SituationProDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all SituationPros");
        return situationProRepository.findAllBy(pageable).map(situationProMapper::toDto);
    }

    public Mono<Long> countAll() {
        return situationProRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<SituationProDTO> findOne(Long id) {
        LOG.debug("Request to get SituationPro : {}", id);
        return situationProRepository.findById(id).map(situationProMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete SituationPro : {}", id);
        return situationProRepository.deleteById(id);
    }
}
