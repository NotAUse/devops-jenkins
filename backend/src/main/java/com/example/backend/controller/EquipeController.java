package com.example.backend.controller;

import com.example.backend.model.Equipe;
import com.example.backend.repository.EquipeRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/equipes")
public class EquipeController {

    private final EquipeRepository repository;

    public EquipeController(EquipeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Equipe> findAll() {
        return repository.findAll();
    }

    @PostMapping
    public Equipe create(@RequestBody Equipe equipe) {
        return repository.save(equipe);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
