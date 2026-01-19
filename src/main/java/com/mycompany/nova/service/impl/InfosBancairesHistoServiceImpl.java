package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.InfosBancairesHistoRepository;
import com.mycompany.nova.service.InfosBancairesHistoService;
import com.mycompany.nova.service.dto.InfosBancairesHistoDTO;
import com.mycompany.nova.service.mapper.InfosBancairesHistoMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.InfosBancairesHisto}.
 */
@Service
@Transactional
public class InfosBancairesHistoServiceImpl implements InfosBancairesHistoService {

    private static final Logger LOG = LoggerFactory.getLogger(InfosBancairesHistoServiceImpl.class);

    private final InfosBancairesHistoRepository infosBancairesHistoRepository;

    private final InfosBancairesHistoMapper infosBancairesHistoMapper;

    public InfosBancairesHistoServiceImpl(
        InfosBancairesHistoRepository infosBancairesHistoRepository,
        InfosBancairesHistoMapper infosBancairesHistoMapper
    ) {
        this.infosBancairesHistoRepository = infosBancairesHistoRepository;
        this.infosBancairesHistoMapper = infosBancairesHistoMapper;
    }

    @Override
    public Mono<InfosBancairesHistoDTO> save(InfosBancairesHistoDTO infosBancairesHistoDTO) {
        LOG.debug("Request to save InfosBancairesHisto : {}", infosBancairesHistoDTO);
        return infosBancairesHistoRepository
            .save(infosBancairesHistoMapper.toEntity(infosBancairesHistoDTO))
            .map(infosBancairesHistoMapper::toDto);
    }

    @Override
    public Mono<InfosBancairesHistoDTO> update(InfosBancairesHistoDTO infosBancairesHistoDTO) {
        LOG.debug("Request to update InfosBancairesHisto : {}", infosBancairesHistoDTO);
        return infosBancairesHistoRepository
            .save(infosBancairesHistoMapper.toEntity(infosBancairesHistoDTO))
            .map(infosBancairesHistoMapper::toDto);
    }

    @Override
    public Mono<InfosBancairesHistoDTO> partialUpdate(InfosBancairesHistoDTO infosBancairesHistoDTO) {
        LOG.debug("Request to partially update InfosBancairesHisto : {}", infosBancairesHistoDTO);

        return infosBancairesHistoRepository
            .findById(infosBancairesHistoDTO.getId())
            .map(existingInfosBancairesHisto -> {
                infosBancairesHistoMapper.partialUpdate(existingInfosBancairesHisto, infosBancairesHistoDTO);

                return existingInfosBancairesHisto;
            })
            .flatMap(infosBancairesHistoRepository::save)
            .map(infosBancairesHistoMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<InfosBancairesHistoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all InfosBancairesHistos");
        return infosBancairesHistoRepository.findAllBy(pageable).map(infosBancairesHistoMapper::toDto);
    }

    public Mono<Long> countAll() {
        return infosBancairesHistoRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<InfosBancairesHistoDTO> findOne(Long id) {
        LOG.debug("Request to get InfosBancairesHisto : {}", id);
        return infosBancairesHistoRepository.findById(id).map(infosBancairesHistoMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete InfosBancairesHisto : {}", id);
        return infosBancairesHistoRepository.deleteById(id);
    }
}
