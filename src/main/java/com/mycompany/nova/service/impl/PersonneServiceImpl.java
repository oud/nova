package com.mycompany.nova.service.impl;

import com.mycompany.nova.repository.PersonneRepository;
import com.mycompany.nova.service.PersonneService;
import com.mycompany.nova.service.dto.PersonneDTO;
import com.mycompany.nova.service.mapper.PersonneMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Service Implementation for managing {@link com.mycompany.nova.domain.Personne}.
 */
@Service
@Transactional
public class PersonneServiceImpl implements PersonneService {

    private static final Logger LOG = LoggerFactory.getLogger(PersonneServiceImpl.class);

    private final PersonneRepository personneRepository;

    private final PersonneMapper personneMapper;

    public PersonneServiceImpl(PersonneRepository personneRepository, PersonneMapper personneMapper) {
        this.personneRepository = personneRepository;
        this.personneMapper = personneMapper;
    }

    @Override
    public Mono<PersonneDTO> save(PersonneDTO personneDTO) {
        LOG.debug("Request to save Personne : {}", personneDTO);
        return personneRepository.save(personneMapper.toEntity(personneDTO)).map(personneMapper::toDto);
    }

    @Override
    public Mono<PersonneDTO> update(PersonneDTO personneDTO) {
        LOG.debug("Request to update Personne : {}", personneDTO);
        return personneRepository.save(personneMapper.toEntity(personneDTO)).map(personneMapper::toDto);
    }

    @Override
    public Mono<PersonneDTO> partialUpdate(PersonneDTO personneDTO) {
        LOG.debug("Request to partially update Personne : {}", personneDTO);

        return personneRepository
            .findById(personneDTO.getId())
            .map(existingPersonne -> {
                personneMapper.partialUpdate(existingPersonne, personneDTO);

                return existingPersonne;
            })
            .flatMap(personneRepository::save)
            .map(personneMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Flux<PersonneDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Personnes");
        return personneRepository.findAllBy(pageable).map(personneMapper::toDto);
    }

    public Mono<Long> countAll() {
        return personneRepository.count();
    }

    @Override
    @Transactional(readOnly = true)
    public Mono<PersonneDTO> findOne(Long id) {
        LOG.debug("Request to get Personne : {}", id);
        return personneRepository.findById(id).map(personneMapper::toDto);
    }

    @Override
    public Mono<Void> delete(Long id) {
        LOG.debug("Request to delete Personne : {}", id);
        return personneRepository.deleteById(id);
    }
}
