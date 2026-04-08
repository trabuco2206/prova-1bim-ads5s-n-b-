package controllers;

import lombok.RequiredArgsConstructor;
import models.PerifericoModel;
import org.springframework.web.bind.annotation.*;
import services.PerifericoService;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/periferico")
@CrossOrigin("*")
public class PerifericoController {
    private final PerifericoService perifericoService;

    @PostMapping
    public PerifericoModel save(@RequestBody PerifericoModel perifericoModel) {
        return perifericoService.save(perifericoModel);
    }

    @PutMapping
    public PerifericoModel update(@RequestBody PerifericoModel perifericoModel) {
        return perifericoService.update(perifericoModel);
    }

    @GetMapping
    public List<PerifericoModel> findAll() {
        return perifericoService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<PerifericoModel> findById(@PathVariable Long id) {
        return perifericoService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        perifericoService.deleteById(id);
    }
}


