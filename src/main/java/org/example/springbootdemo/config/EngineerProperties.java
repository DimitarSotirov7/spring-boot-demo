package org.example.springbootdemo.config;

import jakarta.validation.constraints.Min;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties("app.engineer")
public record EngineerProperties(
        @Min(1) int maxCount
) {}
