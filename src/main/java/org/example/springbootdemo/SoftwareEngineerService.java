package org.example.springbootdemo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    public List<SoftwareEngineerDto> getSoftwareEngineers() {
        return softwareEngineerRepository.findAll().stream().map(x ->
                new SoftwareEngineerDto(
                        x.getId(), x.getName(), x.getTechStack()
                )).toList();
    }

    public SoftwareEngineerDto getSoftwareEngineerById(Integer id) {
        var entity = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new SoftwareEngineerNotFoundException(id));
        return new SoftwareEngineerDto(entity.getId(), entity.getName(), entity.getTechStack());
    }

    public void deleteSoftwareEngineer(Integer id) {
        if (!softwareEngineerRepository.existsById(id)) {
            throw new SoftwareEngineerNotFoundException(id);
        }
        softwareEngineerRepository.deleteById(id);
    }

    public void addSoftwareEngineer(SoftwareEngineerDto softwareEngineer) {
        if (softwareEngineerRepository.existsById(softwareEngineer.id())) {
            throw new SoftwareEngineerFoundException(softwareEngineer.id());
        }
        softwareEngineerRepository.save(new SoftwareEngineer(
                softwareEngineer.techStack(),
                softwareEngineer.name(),
                softwareEngineer.id()
        ));
    }

    public SoftwareEngineerDto updateSoftwareEngineer(Integer id, SoftwareEngineerDto update) {
        var entity = softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new SoftwareEngineerNotFoundException(id));
        entity.setName(update.name());
        entity.setTechStack(update.techStack());
        softwareEngineerRepository.save(entity);
        return new SoftwareEngineerDto(entity.getId(), entity.getName(), entity.getTechStack());
    }
}
