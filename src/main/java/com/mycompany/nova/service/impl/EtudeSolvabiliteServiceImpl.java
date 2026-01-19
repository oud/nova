package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.EtudeSolvabiliteRepository;
import com.mycompany.nova.service.EtudeSolvabiliteService;
import com.mycompany.nova.service.dto.EtudeSolvabiliteDTO;
import com.mycompany.nova.service.mapper.EtudeSolvabiliteMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.EtudeSolvabilite}.
 */
@Service
@Transactional
public class EtudeSolvabiliteServiceImpl implements EtudeSolvabiliteService {

    private static final Logger LOG = LoggerFactory.getLogger(EtudeSolvabiliteServiceImpl.class);

    private final EtudeSolvabiliteRepository etudeSolvabiliteRepository;

    private final EtudeSolvabiliteMapper etudeSolvabiliteMapper;

    public EtudeSolvabiliteServiceImpl(
        EtudeSolvabiliteRepository etudeSolvabiliteRepository,
        EtudeSolvabiliteMapper etudeSolvabiliteMapper
    ) {
        this.etudeSolvabiliteRepository = etudeSolvabiliteRepository;
        this.etudeSolvabiliteMapper = etudeSolvabiliteMapper;
    }

    @Override
    public Mono<EtudeSolvabiliteDTO> save(EtudeSolvabiliteDTO etudeSolvabiliteDTO) {
        LOG.debug("Request to save EtudeSolvabilite : {}", etudeSolvabiliteDTO);
        return etudeSolvabiliteRepository.save(etudeSolvabiliteMapper.toEntity(etudeSolvabiliteDTO)).map(etudeSolvabiliteMapper::toDto);
    }

    @Override
    public Mono<EtudeSolvabiliteDTO> update(EtudeSolvabiliteDTO etudeSolvabiliteDTO) {
        LOG.debug("Request to update EtudeSolvabilite : {}", etudeSolvabiliteDTO);
        return etudeSolvabiliteRepository.save(etudeSolvabiliteMapper.toEntity(etudeSolvabiliteDTO)).map(etudeSolvabiliteMapper::toDto);
    }

    @Override
    public Mono<EtudeSolvabiliteDTO> partialUpdate(EtudeSolvabiliteDTO etudeSolvabiliteDTO) {
        LOG.debug("Request to partially update EtudeSolvabilite : {}", etudeSolvabiliteDTO);

        return etudeSolvabiliteRepository
            .findById(etudeSolvabiliteDTO.getId())
            .map(existingEtudeSolvabilite -> {
                etudeSolvabiliteMapper.partialUpdate(existingEtudeSolvabilite, etudeSolvabiliteDTO);

                return existingEtudeSolvabilite;
            })
            .flatMap(etudeSolvabiliteRepository::save)
            .map(etudeSolvabiliteMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<EtudeSolvabiliteDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all EtudeSolvabilites");
        return etudeSolvabiliteRepository.findAllBy(pageable).map(etudeSolvabiliteMapper::toDto);
    }

    public Mono<Long> countAll() {
        return etudeSolvabiliteRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<EtudeSolvabiliteDTO> findOne(Long id) {
        LOG.debug("Request to get EtudeSolvabilite : {}", id);
        return etudeSolvabiliteRepository.findById(id).map(etudeSolvabiliteMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete EtudeSolvabilite : {}", id);
        return etudeSolvabiliteRepository.deleteById(id);
    }
}
