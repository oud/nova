package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.MoisSolvabiliteRepository;
import com.mycompany.nova.service.MoisSolvabiliteService;
import com.mycompany.nova.service.dto.MoisSolvabiliteDTO;
import com.mycompany.nova.service.mapper.MoisSolvabiliteMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.MoisSolvabilite}.
 */
@Service
@Transactional
public class MoisSolvabiliteServiceImpl implements MoisSolvabiliteService {

    private static final Logger LOG = LoggerFactory.getLogger(MoisSolvabiliteServiceImpl.class);

    private final MoisSolvabiliteRepository moisSolvabiliteRepository;

    private final MoisSolvabiliteMapper moisSolvabiliteMapper;

    public MoisSolvabiliteServiceImpl(MoisSolvabiliteRepository moisSolvabiliteRepository, MoisSolvabiliteMapper moisSolvabiliteMapper) {
        this.moisSolvabiliteRepository = moisSolvabiliteRepository;
        this.moisSolvabiliteMapper = moisSolvabiliteMapper;
    }

    @Override
    public Mono<MoisSolvabiliteDTO> save(MoisSolvabiliteDTO moisSolvabiliteDTO) {
        LOG.debug("Request to save MoisSolvabilite : {}", moisSolvabiliteDTO);
        return moisSolvabiliteRepository.save(moisSolvabiliteMapper.toEntity(moisSolvabiliteDTO)).map(moisSolvabiliteMapper::toDto);
    }

    @Override
    public Mono<MoisSolvabiliteDTO> update(MoisSolvabiliteDTO moisSolvabiliteDTO) {
        LOG.debug("Request to update MoisSolvabilite : {}", moisSolvabiliteDTO);
        return moisSolvabiliteRepository.save(moisSolvabiliteMapper.toEntity(moisSolvabiliteDTO)).map(moisSolvabiliteMapper::toDto);
    }

    @Override
    public Mono<MoisSolvabiliteDTO> partialUpdate(MoisSolvabiliteDTO moisSolvabiliteDTO) {
        LOG.debug("Request to partially update MoisSolvabilite : {}", moisSolvabiliteDTO);

        return moisSolvabiliteRepository
            .findById(moisSolvabiliteDTO.getId())
            .map(existingMoisSolvabilite -> {
                moisSolvabiliteMapper.partialUpdate(existingMoisSolvabilite, moisSolvabiliteDTO);

                return existingMoisSolvabilite;
            })
            .flatMap(moisSolvabiliteRepository::save)
            .map(moisSolvabiliteMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<MoisSolvabiliteDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all MoisSolvabilites");
        return moisSolvabiliteRepository.findAllBy(pageable).map(moisSolvabiliteMapper::toDto);
    }

    public Mono<Long> countAll() {
        return moisSolvabiliteRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<MoisSolvabiliteDTO> findOne(Long id) {
        LOG.debug("Request to get MoisSolvabilite : {}", id);
        return moisSolvabiliteRepository.findById(id).map(moisSolvabiliteMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete MoisSolvabilite : {}", id);
        return moisSolvabiliteRepository.deleteById(id);
    }
}
