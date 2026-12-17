package com.example.backend.controller;

import com.example.backend.dto.EquipeDto;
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
    public List<EquipeDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @PostMapping
    public EquipeDto create(@RequestBody EquipeDto dto) {
        Equipe equipe = new Equipe();
        equipe.setNom(dto.nom());
        equipe.setNombreMembres(dto.nombreMembres());
        return toDto(repository.save(equipe));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }

    private EquipeDto toDto(Equipe equipe) {
        return new EquipeDto(equipe.getId(), equipe.getNom(), equipe.getNombreMembres());
    }
}
