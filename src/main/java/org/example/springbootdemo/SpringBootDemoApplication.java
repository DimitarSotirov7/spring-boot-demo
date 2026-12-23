package org.example.springbootdemo;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@ConfigurationPropertiesScan
@RestController
public class SpringBootDemoApplication {

    public static void main(String[] args) {
        // Older JDK/Windows tzdata reports "Europe/Kiev", which current PostgreSQL rejects.
        if ("Europe/Kiev".equals(TimeZone.getDefault().getID())) {
            TimeZone.setDefault(TimeZone.getTimeZone("Europe/Kyiv"));
        }
        SpringApplication.run(SpringBootDemoApplication.class, args);
    }

    @GetMapping
    public String helloWorld() {
        return "Hello World";
    }

}
