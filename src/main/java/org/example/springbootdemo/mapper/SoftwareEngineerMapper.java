package org.example.springbootdemo.mapper;

import org.example.springbootdemo.dto.SoftwareEngineerDto;
import org.example.springbootdemo.model.SoftwareEngineer;
import org.springframework.stereotype.Component;

@Component
public class SoftwareEngineerMapper {

    public SoftwareEngineerDto toDto(SoftwareEngineer entity) {
        return new SoftwareEngineerDto(entity.getId(), entity.getName(), entity.getTechStack());
    }

    public SoftwareEngineer toEntity(SoftwareEngineerDto dto) {
        return new SoftwareEngineer(dto.techStack(), dto.name(), null);
    }
}
