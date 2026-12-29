package org.example.springbootdemo.service;

import org.example.springbootdemo.config.EngineerProperties;
import org.example.springbootdemo.dto.SoftwareEngineerDto;
import org.example.springbootdemo.exception.EngineerLimitReachedException;
import org.example.springbootdemo.exception.SoftwareEngineerNotFoundException;
import org.example.springbootdemo.mapper.SoftwareEngineerMapper;
import org.example.springbootdemo.messaging.EngineerCreatedEvent;
import org.example.springbootdemo.messaging.EngineerEventPublisher;
import org.example.springbootdemo.repository.SoftwareEngineerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;
    private final SoftwareEngineerMapper mapper;
    private final EngineerEventPublisher publisher;
    private final EngineerProperties properties;
    private static final Logger log = LoggerFactory.getLogger(SoftwareEngineerService.class);

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository,
                                   SoftwareEngineerMapper mapper,
                                   EngineerEventPublisher publisher,
                                   EngineerProperties properties) {
        this.softwareEngineerRepository = softwareEngineerRepository;
        this.mapper = mapper;
        this.publisher = publisher;
        this.properties = properties;
    }

    public Page<SoftwareEngineerDto> getSoftwareEngineers(String techStack, Pageable pageable) {
        var page = techStack == null
                ? softwareEngineerRepository.findAll(pageable)
                : softwareEngineerRepository.findByTechStack(techStack, pageable);
        if (page.getTotalElements() == 0 && techStack != null) {
            log.info("There are no items with {} tech stack.", techStack);
        }
        return page.map(mapper::toDto);
    }

    public SoftwareEngineerDto getSoftwareEngineerById(Integer id) {
        var entity = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Retrieving engineer with {} doesn't exist", id);
                    return new SoftwareEngineerNotFoundException(id);
                });
        return mapper.toDto(entity);
    }

    public void deleteSoftwareEngineer(Integer id) {
        if (!softwareEngineerRepository.existsById(id)) {
            log.warn("Deleting engineer with {} doesn't exist", id);
            throw new SoftwareEngineerNotFoundException(id);
        }
        softwareEngineerRepository.deleteById(id);
        log.info("Deleted engineer with id: {}", id);
    }

    public SoftwareEngineerDto addSoftwareEngineer(SoftwareEngineerDto softwareEngineer) {
        if (softwareEngineerRepository.count() >= properties.maxCount()) {
            log.warn("Engineer limit of {} reached", properties.maxCount());
            throw new EngineerLimitReachedException(properties.maxCount());
        }
        var entity = softwareEngineerRepository.save(mapper.toEntity(softwareEngineer));
        log.info("Created engineer with id: {}", entity.getId());

        publisher.engineerCreated(
                new EngineerCreatedEvent(entity.getId(), entity.getName(), entity.getTechStack()));

        return new SoftwareEngineerDto(entity.getId(), entity.getName(), entity.getTechStack());
    }

    public SoftwareEngineerDto updateSoftwareEngineer(Integer id, SoftwareEngineerDto update) {
        var entity = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Updating engineer with {} doesn't exist", id);
                    return new SoftwareEngineerNotFoundException(id);
                });
        entity.setName(update.name());
        entity.setTechStack(update.techStack());
        softwareEngineerRepository.save(entity);
        log.info("Updated engineer with id: {}", entity.getId());
        return mapper.toDto(entity);
    }
}
