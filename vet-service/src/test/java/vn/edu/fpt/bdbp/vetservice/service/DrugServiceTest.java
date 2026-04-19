package vn.edu.fpt.bdbp.vetservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.DrugType;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DrugServiceTest {

    @Mock
    private DrugRepository repository;

    @InjectMocks
    private DrugService drugService;

    private static Drug sample() {
        return Drug.builder()
                .id(1)
                .code("RX")
                .name("Med")
                .quantity(5)
                .type(DrugType.TREATMENT)
                .unit("viên")
                .build();
    }

    @Test
    void create_duplicate_throws() {
        Drug d = sample();
        when(repository.existsByCode("RX")).thenReturn(true);
        assertThrows(RuntimeException.class, () -> drugService.create(d));
    }

    @Test
    void create_success() {
        Drug d = sample();
        when(repository.existsByCode("RX")).thenReturn(false);
        when(repository.save(any(Drug.class))).thenAnswer(inv -> inv.getArgument(0));
        assertNotNull(drugService.create(d));
    }

    @Test
    void getById_notFound_throws() {
        when(repository.findById(1)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> drugService.getById(1));
    }

    @Test
    void getByCode_notFound_throws() {
        when(repository.findByCode("X")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> drugService.getByCode("X"));
    }

    @Test
    void update_success() {
        Drug existing = sample();
        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(any(Drug.class))).thenAnswer(inv -> inv.getArgument(0));
        Drug patch = sample();
        patch.setName("New");
        patch.setQuantity(10);
        patch.setType(DrugType.VACCINE);
        patch.setUnit("lọ");

        Drug out = drugService.update(1, patch);

        assertEquals("New", out.getName());
        assertEquals(DrugType.VACCINE, out.getType());
    }

    @Test
    void delete_notFound_throws() {
        when(repository.existsById(1)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> drugService.delete(1));
    }

    @Test
    void delete_success() {
        when(repository.existsById(1)).thenReturn(true);
        drugService.delete(1);
        verify(repository).deleteById(1);
    }

    @Test
    void search_blank_returnsAll() {
        when(repository.findAll()).thenReturn(List.of(sample()));
        assertEquals(1, drugService.search(null).size());
    }

    @Test
    void search_keyword_delegates() {
        when(repository.findByNameContainingIgnoreCaseOrCodeContainingIgnoreCase("m", "m")).thenReturn(List.of());
        assertTrue(drugService.search("m").isEmpty());
    }

    @Test
    void getByType_filters() {
        Drug a = sample();
        Drug b = sample();
        b.setId(2);
        b.setType(DrugType.VACCINE);
        when(repository.findAll()).thenReturn(List.of(a, b));
        List<Drug> v = drugService.getByType("VACCINE");
        assertEquals(1, v.size());
        assertEquals(DrugType.VACCINE, v.get(0).getType());
    }
}
