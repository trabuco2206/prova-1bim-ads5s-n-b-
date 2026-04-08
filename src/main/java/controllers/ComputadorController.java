package controllers;

import lombok.RequiredArgsConstructor;
import models.ComputadorModel;
import org.springframework.web.bind.annotation.*;
import services.ComputadorService;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/computador")
@CrossOrigin("*")
public class ComputadorController {
    private final ComputadorService computadorService;

    @PostMapping
    public ComputadorModel save(@RequestBody ComputadorModel computadorModel) {
        return computadorService.save(computadorModel);
    }

    @PutMapping
    public ComputadorModel update(@RequestBody ComputadorModel computadorModel) {
        return computadorService.update(computadorModel);
    }

    @GetMapping
    public List<ComputadorModel> findAll() {
        return computadorService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<ComputadorModel> findById(@PathVariable Long id) {
        return computadorService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        computadorService.deleteById(id);
    }
}

