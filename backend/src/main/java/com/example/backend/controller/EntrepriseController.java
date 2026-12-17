package com.example.backend.controller;

import com.example.backend.model.Entreprise;
import com.example.backend.repository.EntrepriseRepository;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/entreprises")
public class EntrepriseController {

    private final EntrepriseRepository repository;

    public EntrepriseController(EntrepriseRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Entreprise> findAll() {
        return repository.findAll();
    }

    @PostMapping
    public Entreprise create(@RequestBody Entreprise entreprise) {
        return repository.save(entreprise);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
