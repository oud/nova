package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.EcheancierMoisStatutHistoRepository;
import com.mycompany.nova.service.EcheancierMoisStatutHistoService;
import com.mycompany.nova.service.dto.EcheancierMoisStatutHistoDTO;
import com.mycompany.nova.service.mapper.EcheancierMoisStatutHistoMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.EcheancierMoisStatutHisto}.
 */
@Service
@Transactional
public class EcheancierMoisStatutHistoServiceImpl implements EcheancierMoisStatutHistoService {

    private static final Logger LOG = LoggerFactory.getLogger(EcheancierMoisStatutHistoServiceImpl.class);

    private final EcheancierMoisStatutHistoRepository echeancierMoisStatutHistoRepository;

    private final EcheancierMoisStatutHistoMapper echeancierMoisStatutHistoMapper;

    public EcheancierMoisStatutHistoServiceImpl(
        EcheancierMoisStatutHistoRepository echeancierMoisStatutHistoRepository,
        EcheancierMoisStatutHistoMapper echeancierMoisStatutHistoMapper
    ) {
        this.echeancierMoisStatutHistoRepository = echeancierMoisStatutHistoRepository;
        this.echeancierMoisStatutHistoMapper = echeancierMoisStatutHistoMapper;
    }

    @Override
    public Mono<EcheancierMoisStatutHistoDTO> save(EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO) {
        LOG.debug("Request to save EcheancierMoisStatutHisto : {}", echeancierMoisStatutHistoDTO);
        return echeancierMoisStatutHistoRepository
            .save(echeancierMoisStatutHistoMapper.toEntity(echeancierMoisStatutHistoDTO))
            .map(echeancierMoisStatutHistoMapper::toDto);
    }

    @Override
    public Mono<EcheancierMoisStatutHistoDTO> update(EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO) {
        LOG.debug("Request to update EcheancierMoisStatutHisto : {}", echeancierMoisStatutHistoDTO);
        return echeancierMoisStatutHistoRepository
            .save(echeancierMoisStatutHistoMapper.toEntity(echeancierMoisStatutHistoDTO))
            .map(echeancierMoisStatutHistoMapper::toDto);
    }

    @Override
    public Mono<EcheancierMoisStatutHistoDTO> partialUpdate(EcheancierMoisStatutHistoDTO echeancierMoisStatutHistoDTO) {
        LOG.debug("Request to partially update EcheancierMoisStatutHisto : {}", echeancierMoisStatutHistoDTO);

        return echeancierMoisStatutHistoRepository
            .findById(echeancierMoisStatutHistoDTO.getId())
            .map(existingEcheancierMoisStatutHisto -> {
                echeancierMoisStatutHistoMapper.partialUpdate(existingEcheancierMoisStatutHisto, echeancierMoisStatutHistoDTO);

                return existingEcheancierMoisStatutHisto;
            })
            .flatMap(echeancierMoisStatutHistoRepository::save)
            .map(echeancierMoisStatutHistoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<EcheancierMoisStatutHistoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all EcheancierMoisStatutHistos");
        return echeancierMoisStatutHistoRepository.findAllBy(pageable).map(echeancierMoisStatutHistoMapper::toDto);
    }

    public Mono<Long> countAll() {
        return echeancierMoisStatutHistoRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<EcheancierMoisStatutHistoDTO> findOne(Long id) {
        LOG.debug("Request to get EcheancierMoisStatutHisto : {}", id);
        return echeancierMoisStatutHistoRepository.findById(id).map(echeancierMoisStatutHistoMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete EcheancierMoisStatutHisto : {}", id);
        return echeancierMoisStatutHistoRepository.deleteById(id);
    }
}
