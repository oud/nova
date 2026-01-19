package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.BeneficiaireRepository;
import com.mycompany.nova.service.BeneficiaireService;
import com.mycompany.nova.service.dto.BeneficiaireDTO;
import com.mycompany.nova.service.mapper.BeneficiaireMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.Beneficiaire}.
 */
@Service
@Transactional
public class BeneficiaireServiceImpl implements BeneficiaireService {

    private static final Logger LOG = LoggerFactory.getLogger(BeneficiaireServiceImpl.class);

    private final BeneficiaireRepository beneficiaireRepository;

    private final BeneficiaireMapper beneficiaireMapper;

    public BeneficiaireServiceImpl(BeneficiaireRepository beneficiaireRepository, BeneficiaireMapper beneficiaireMapper) {
        this.beneficiaireRepository = beneficiaireRepository;
        this.beneficiaireMapper = beneficiaireMapper;
    }

    @Override
    public Mono<BeneficiaireDTO> save(BeneficiaireDTO beneficiaireDTO) {
        LOG.debug("Request to save Beneficiaire : {}", beneficiaireDTO);
        return beneficiaireRepository.save(beneficiaireMapper.toEntity(beneficiaireDTO)).map(beneficiaireMapper::toDto);
    }

    @Override
    public Mono<BeneficiaireDTO> update(BeneficiaireDTO beneficiaireDTO) {
        LOG.debug("Request to update Beneficiaire : {}", beneficiaireDTO);
        return beneficiaireRepository.save(beneficiaireMapper.toEntity(beneficiaireDTO)).map(beneficiaireMapper::toDto);
    }

    @Override
    public Mono<BeneficiaireDTO> partialUpdate(BeneficiaireDTO beneficiaireDTO) {
        LOG.debug("Request to partially update Beneficiaire : {}", beneficiaireDTO);

        return beneficiaireRepository
            .findById(beneficiaireDTO.getId())
            .map(existingBeneficiaire -> {
                beneficiaireMapper.partialUpdate(existingBeneficiaire, beneficiaireDTO);

                return existingBeneficiaire;
            })
            .flatMap(beneficiaireRepository::save)
            .map(beneficiaireMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<BeneficiaireDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Beneficiaires");
        return beneficiaireRepository.findAllBy(pageable).map(beneficiaireMapper::toDto);
    }

    public Mono<Long> countAll() {
        return beneficiaireRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<BeneficiaireDTO> findOne(Long id) {
        LOG.debug("Request to get Beneficiaire : {}", id);
        return beneficiaireRepository.findById(id).map(beneficiaireMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete Beneficiaire : {}", id);
        return beneficiaireRepository.deleteById(id);
    }
}
