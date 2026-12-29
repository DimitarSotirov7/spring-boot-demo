package org.example.springbootdemo.controller;

import org.example.springbootdemo.dto.SoftwareEngineerDto;
import org.example.springbootdemo.service.SoftwareEngineerService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("api/v1/software-engineer")
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public PagedModel<SoftwareEngineerDto> getAllEngineers(
            @RequestParam(required = false) String techStack,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return new PagedModel<>(softwareEngineerService.getSoftwareEngineers(techStack, pageable));
    }

    @GetMapping("{id}")
    public SoftwareEngineerDto getEngineerById(@PathVariable Integer id) {
        return softwareEngineerService.getSoftwareEngineerById(id);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEngineer(@PathVariable Integer id) {
        softwareEngineerService.deleteSoftwareEngineer(id);
    }

    @PostMapping
    public ResponseEntity<SoftwareEngineerDto> addEngineer(@RequestBody @Valid SoftwareEngineerDto softwareEngineer) {
        var created = softwareEngineerService.addSoftwareEngineer(softwareEngineer);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("{id}")
    public SoftwareEngineerDto updateEngineer(@PathVariable Integer id,
                                           @RequestBody @Valid SoftwareEngineerDto softwareEngineer) {
        return softwareEngineerService.updateSoftwareEngineer(id, softwareEngineer);
    }
}
