package org.example.springbootdemo.service;

import org.example.springbootdemo.config.EngineerProperties;
import org.example.springbootdemo.dto.SoftwareEngineerDto;
import org.example.springbootdemo.exception.EngineerLimitReachedException;
import org.example.springbootdemo.exception.SoftwareEngineerNotFoundException;
import org.example.springbootdemo.mapper.SoftwareEngineerMapper;
import org.example.springbootdemo.messaging.EngineerCreatedEvent;
import org.example.springbootdemo.messaging.EngineerEventPublisher;
import org.example.springbootdemo.model.SoftwareEngineer;
import org.example.springbootdemo.repository.SoftwareEngineerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SoftwareEngineerServiceTest {

    @Mock
    SoftwareEngineerRepository repository;

    SoftwareEngineerService service;

    @Mock
    EngineerEventPublisher publisher;

    @BeforeEach
    void setUp() {
        service = new SoftwareEngineerService(
                repository, new SoftwareEngineerMapper(), publisher, new EngineerProperties(2));
    }

    @Test
    void addSavesEngineerAndReturnsGeneratedId() {
        when(repository.count()).thenReturn(1L);
        // the client's id (99) must not reach the database
        when(repository.save(new SoftwareEngineer("Java", "Mitko", null)))
                .thenReturn(new SoftwareEngineer("Java", "Mitko", 1));

        var result = service.addSoftwareEngineer(new SoftwareEngineerDto(99, "Mitko", "Java"));

        assertEquals(new SoftwareEngineerDto(1, "Mitko", "Java"), result);

        verify(publisher).engineerCreated(new EngineerCreatedEvent(1, "Mitko", "Java"));
    }

    @Test
    void addThrowsAndSavesNothingWhenLimitIsReached() {
        when(repository.count()).thenReturn(2L);
        var dto = new SoftwareEngineerDto(null, "Mitko", "Java");

        assertThrows(EngineerLimitReachedException.class, () -> service.addSoftwareEngineer(dto));

        verify(repository, never()).save(any());

        verify(publisher, never()).engineerCreated(any());
    }

    @Test
    void getByIdThrowsWhenEngineerIsMissing() {
        when(repository.findById(999)).thenReturn(Optional.empty());

        assertThrows(SoftwareEngineerNotFoundException.class,
                () -> service.getSoftwareEngineerById(999));
    }

    @Test
    void updateChangesFieldsAndSaves() {
        var entity = new SoftwareEngineer("Java 21", "Mitko", 1);
        when(repository.findById(1)).thenReturn(Optional.of(entity));

        var result = service.updateSoftwareEngineer(1, new SoftwareEngineerDto(null, "Dimitar", "Java 25"));

        assertEquals(new SoftwareEngineerDto(1, "Dimitar", "Java 25"), result);
        verify(repository).save(entity);
    }

    @Test
    void deleteRemovesExistingEngineer() {
        when(repository.existsById(1)).thenReturn(true);

        service.deleteSoftwareEngineer(1);

        verify(repository).deleteById(1);
    }

    @Test
    void deleteThrowsWhenEngineerIsMissing() {
        when(repository.existsById(999)).thenReturn(false);

        assertThrows(SoftwareEngineerNotFoundException.class,
                () -> service.deleteSoftwareEngineer(999));

        verify(repository, never()).deleteById(any());
    }
}
