package com.example.backend.controller;

import com.example.backend.dto.EntrepriseDto;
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
    public List<EntrepriseDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @PostMapping
    public EntrepriseDto create(@RequestBody EntrepriseDto dto) {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom(dto.nom());
        entreprise.setSecteur(dto.secteur());
        return toDto(repository.save(entreprise));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    private EntrepriseDto toDto(Entreprise entreprise) {
        return new EntrepriseDto(entreprise.getId(), entreprise.getNom(), entreprise.getSecteur());
    }
}
