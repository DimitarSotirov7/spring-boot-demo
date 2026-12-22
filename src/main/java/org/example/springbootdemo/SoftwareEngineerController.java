package org.example.springbootdemo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineer")
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEngineerDto> getAllEngineers() {
        return softwareEngineerService.getSoftwareEngineers();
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
    public SoftwareEngineerDto addEngineer(@RequestBody @Valid SoftwareEngineerDto softwareEngineer) {
        return softwareEngineerService.addSoftwareEngineer(softwareEngineer);
    }

    @PutMapping("{id}")
    public SoftwareEngineerDto updateEngineer(@PathVariable Integer id,
                                           @RequestBody @Valid SoftwareEngineerDto softwareEngineer) {
        return softwareEngineerService.updateSoftwareEngineer(id, softwareEngineer);
    }
}
