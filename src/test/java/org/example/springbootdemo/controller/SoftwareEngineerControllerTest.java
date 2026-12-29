package org.example.springbootdemo.controller;

import org.example.springbootdemo.dto.SoftwareEngineerDto;
import org.example.springbootdemo.exception.EngineerLimitReachedException;
import org.example.springbootdemo.exception.SoftwareEngineerNotFoundException;
import org.example.springbootdemo.service.SoftwareEngineerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SoftwareEngineerController.class)
class SoftwareEngineerControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    SoftwareEngineerService service;

    @Test
    void createReturns201WithLocation() throws Exception {
        // arrange
        when(service.addSoftwareEngineer(any()))
                .thenReturn(new SoftwareEngineerDto(1, "Mitko", "Java"));

        // act and assert
        mockMvc.perform(post("/api/v1/software-engineer")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"name": "Mitko", "techStack": "Java"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location",
                        "http://localhost/api/v1/software-engineer/1"))
                .andExpect(jsonPath("$.name").value("Mitko"));
    }

    @Test
    void createReturns400WhenNameIsBlank() throws Exception {
        mockMvc.perform(post("/api/v1/software-engineer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "", "techStack": "Java"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.name").value("name is required"));

        verifyNoInteractions(service);
    }

    @Test
    void getByIdReturns404WhenEngineerIsMissing() throws Exception {
        when(service.getSoftwareEngineerById(999))
                .thenThrow(new SoftwareEngineerNotFoundException(999));

        mockMvc.perform(get("/api/v1/software-engineer/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Software engineer 999 not found"));
    }

    @Test
    void createReturns409WhenLimitIsReached() throws Exception {
        when(service.addSoftwareEngineer(any()))
                .thenThrow(new EngineerLimitReachedException(100));

        mockMvc.perform(post("/api/v1/software-engineer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Mitko", "techStack": "Java"}
                                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value("Cannot add more than 100 software engineers"));
    }
}
