package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.ModePaiementRepository;
import com.mycompany.nova.service.ModePaiementService;
import com.mycompany.nova.service.dto.ModePaiementDTO;
import com.mycompany.nova.service.mapper.ModePaiementMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.ModePaiement}.
 */
@Service
@Transactional
public class ModePaiementServiceImpl implements ModePaiementService {

    private static final Logger LOG = LoggerFactory.getLogger(ModePaiementServiceImpl.class);

    private final ModePaiementRepository modePaiementRepository;

    private final ModePaiementMapper modePaiementMapper;

    public ModePaiementServiceImpl(ModePaiementRepository modePaiementRepository, ModePaiementMapper modePaiementMapper) {
        this.modePaiementRepository = modePaiementRepository;
        this.modePaiementMapper = modePaiementMapper;
    }

    @Override
    public Mono<ModePaiementDTO> save(ModePaiementDTO modePaiementDTO) {
        LOG.debug("Request to save ModePaiement : {}", modePaiementDTO);
        return modePaiementRepository.save(modePaiementMapper.toEntity(modePaiementDTO)).map(modePaiementMapper::toDto);
    }

    @Override
    public Mono<ModePaiementDTO> update(ModePaiementDTO modePaiementDTO) {
        LOG.debug("Request to update ModePaiement : {}", modePaiementDTO);
        return modePaiementRepository.save(modePaiementMapper.toEntity(modePaiementDTO)).map(modePaiementMapper::toDto);
    }

    @Override
    public Mono<ModePaiementDTO> partialUpdate(ModePaiementDTO modePaiementDTO) {
        LOG.debug("Request to partially update ModePaiement : {}", modePaiementDTO);

        return modePaiementRepository
            .findById(modePaiementDTO.getId())
            .map(existingModePaiement -> {
                modePaiementMapper.partialUpdate(existingModePaiement, modePaiementDTO);

                return existingModePaiement;
            })
            .flatMap(modePaiementRepository::save)
            .map(modePaiementMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<ModePaiementDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all ModePaiements");
        return modePaiementRepository.findAllBy(pageable).map(modePaiementMapper::toDto);
    }

    public Mono<Long> countAll() {
        return modePaiementRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<ModePaiementDTO> findOne(Long id) {
        LOG.debug("Request to get ModePaiement : {}", id);
        return modePaiementRepository.findById(id).map(modePaiementMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete ModePaiement : {}", id);
        return modePaiementRepository.deleteById(id);
    }
}
