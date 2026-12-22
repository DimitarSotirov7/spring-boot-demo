package org.example.springbootdemo;

import org.springframework.stereotype.Component;

@Component
public class SoftwareEngineerMapper {

    SoftwareEngineerDto toDto(SoftwareEngineer entity) {
        return new SoftwareEngineerDto(entity.getId(), entity.getName(), entity.getTechStack());
    }

    SoftwareEngineer toEntity(SoftwareEngineerDto dto) {
        return new SoftwareEngineer(dto.techStack(), dto.name(), null);
    }
}
