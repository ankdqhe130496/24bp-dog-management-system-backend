package vn.edu.fpt.bdbp.vetservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.vetservice.entity.Deworming;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.DrugType;
import vn.edu.fpt.bdbp.vetservice.repository.DewormingRepository;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DewormingServiceTest {

    @Mock
    private DewormingRepository repository;
    @Mock
    private DrugRepository drugRepository;

    @InjectMocks
    private DewormingService dewormingService;

    @Test
    void create_withoutDrug_skipsStock() {
        Deworming d = Deworming.builder()
                .dogCode("D1")
                .dewormingDate(LocalDate.now())
                .build();
        when(repository.save(any(Deworming.class))).thenAnswer(inv -> inv.getArgument(0));

        dewormingService.create(d);

        verify(drugRepository, never()).findByCode(anyString());
    }

    @Test
    void create_deductsDrugStock() {
        Drug drug = Drug.builder().code("DW1").name("Alben").quantity(3).type(DrugType.DEWORMING).unit("v").build();
        Deworming d = Deworming.builder()
                .dogCode("D1")
                .dewormingDate(LocalDate.now())
                .drug(drug)
                .build();
        when(drugRepository.findByCode("DW1")).thenReturn(Optional.of(drug));
        when(drugRepository.save(any(Drug.class))).thenAnswer(inv -> inv.getArgument(0));
        when(repository.save(any(Deworming.class))).thenAnswer(inv -> inv.getArgument(0));

        dewormingService.create(d);

        verify(drugRepository).save(argThat(x -> x.getQuantity() == 2));
    }

    @Test
    void create_drugOutOfStock_throws() {
        Drug drug = Drug.builder().code("DW1").name("Alben").quantity(0).type(DrugType.DEWORMING).build();
        Deworming d = Deworming.builder().dogCode("D1").dewormingDate(LocalDate.now()).drug(drug).build();
        when(drugRepository.findByCode("DW1")).thenReturn(Optional.of(drug));
        assertThrows(RuntimeException.class, () -> dewormingService.create(d));
    }

    @Test
    void create_drugNotFound_throws() {
        Drug ref = new Drug();
        ref.setCode("X");
        Deworming d = Deworming.builder().dogCode("D1").dewormingDate(LocalDate.now()).drug(ref).build();
        when(drugRepository.findByCode("X")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> dewormingService.create(d));
    }

    @Test
    void getAll_getByDogCode_getById() {
        Deworming dw = new Deworming();
        when(repository.findAll()).thenReturn(List.of(dw));
        when(repository.findByDogCode("D1")).thenReturn(List.of(dw));
        when(repository.findById(1)).thenReturn(Optional.of(dw));

        assertEquals(1, dewormingService.getAll().size());
        assertEquals(1, dewormingService.getByDogCode("D1").size());
        assertSame(dw, dewormingService.getById(1));
    }

    @Test
    void getById_notFound_throws() {
        when(repository.findById(9)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> dewormingService.getById(9));
    }

    @Test
    void update_success() {
        Deworming existing = new Deworming();
        existing.setDogCode("D1");
        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(existing)).thenReturn(existing);
        Deworming patch = new Deworming();
        patch.setDogCode("D2");
        patch.setDewormingDate(LocalDate.of(2026, 3, 1));
        patch.setVeterinarian("V");
        patch.setTrainer("T");
        patch.setParasiteGroup("inner");
        patch.setParasiteType("roundworm");
        patch.setNextDueDate(LocalDate.of(2026, 6, 1));
        patch.setNote("n");

        Deworming out = dewormingService.update(1, patch);

        assertEquals("D2", out.getDogCode());
        assertEquals("inner", out.getParasiteGroup());
    }

    @Test
    void delete_notFound_throws() {
        when(repository.existsById(1)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> dewormingService.delete(1));
    }

    @Test
    void delete_success() {
        when(repository.existsById(1)).thenReturn(true);
        dewormingService.delete(1);
        verify(repository).deleteById(1);
    }
}
