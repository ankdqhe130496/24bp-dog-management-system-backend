package vn.edu.fpt.bdbp.vetservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.vetservice.entity.DiseaseDictionary;
import vn.edu.fpt.bdbp.vetservice.repository.DiseaseDictionaryRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DiseaseDictionaryServiceTest {

    @Mock
    private DiseaseDictionaryRepository repository;

    @InjectMocks
    private DiseaseDictionaryService service;

    @Test
    void create_setsCreatedAt() {
        DiseaseDictionary d = new DiseaseDictionary();
        when(repository.save(any(DiseaseDictionary.class))).thenAnswer(inv -> inv.getArgument(0));

        DiseaseDictionary out = service.create(d);

        assertNotNull(out.getCreatedAt());
    }

    @Test
    void getAll_delegates() {
        when(repository.findAll()).thenReturn(List.of());
        assertTrue(service.getAll().isEmpty());
    }

    @Test
    void getById_notFound_throws() {
        when(repository.findById(1)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.getById(1));
    }

    @Test
    void update_success() {
        DiseaseDictionary existing = new DiseaseDictionary();
        existing.setId(1);
        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        DiseaseDictionary patch = new DiseaseDictionary();
        patch.setDiseaseName("Parvo");
        patch.setCategory("virus");
        patch.setCauses("c");
        patch.setSymptoms("s");
        patch.setPrevention("p");
        patch.setTreatmentProtocol("t");

        DiseaseDictionary out = service.update(1, patch);

        assertEquals("Parvo", out.getDiseaseName());
        assertEquals("t", out.getTreatmentProtocol());
    }
}
