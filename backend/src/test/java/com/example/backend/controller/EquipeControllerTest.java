package com.example.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.backend.dto.EquipeDto;
import com.example.backend.model.Equipe;
import com.example.backend.repository.EquipeRepository;
import java.util.List;
import org.junit.jupiter.api.Test;

class EquipeControllerTest {

    private final EquipeRepository repository = mock(EquipeRepository.class);
    private final EquipeController controller = new EquipeController(repository);

    @Test
    void findAllReturnsDtos() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Alpha");
        equipe.setNombreMembres(5);
        when(repository.findAll()).thenReturn(List.of(equipe));

        List<EquipeDto> result = controller.findAll();

        assertEquals(1, result.size());
        assertEquals("Alpha", result.get(0).nom());
        assertEquals(5, result.get(0).nombreMembres());
    }

    @Test
    void createSavesAndReturnsDto() {
        when(repository.save(any(Equipe.class))).thenAnswer(call -> call.getArgument(0));

        EquipeDto result = controller.create(new EquipeDto(null, "Alpha", 5));

        assertEquals("Alpha", result.nom());
    }

    @Test
    void deleteCallsRepository() {
        controller.delete(1L);

        verify(repository).deleteById(1L);
    }
}
