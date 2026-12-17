package com.example.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.backend.dto.EntrepriseDto;
import com.example.backend.model.Entreprise;
import com.example.backend.repository.EntrepriseRepository;
import java.util.List;
import org.junit.jupiter.api.Test;

class EntrepriseControllerTest {

    private final EntrepriseRepository repository = mock(EntrepriseRepository.class);
    private final EntrepriseController controller = new EntrepriseController(repository);

    @Test
    void findAllReturnsDtos() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("Acme");
        entreprise.setSecteur("IT");
        when(repository.findAll()).thenReturn(List.of(entreprise));

        List<EntrepriseDto> result = controller.findAll();

        assertEquals(1, result.size());
        assertEquals("Acme", result.get(0).nom());
        assertEquals("IT", result.get(0).secteur());
    }

    @Test
    void createSavesAndReturnsDto() {
        when(repository.save(any(Entreprise.class))).thenAnswer(call -> call.getArgument(0));

        EntrepriseDto result = controller.create(new EntrepriseDto(null, "Acme", "IT"));

        assertEquals("Acme", result.nom());
    }

    @Test
    void deleteCallsRepository() {
        controller.delete(1L);

        verify(repository).deleteById(1L);
    }
}
