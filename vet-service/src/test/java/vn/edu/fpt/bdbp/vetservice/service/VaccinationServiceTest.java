package vn.edu.fpt.bdbp.vetservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.DrugType;
import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;
import vn.edu.fpt.bdbp.vetservice.repository.VaccinationRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VaccinationServiceTest {

    @Mock
    private VaccinationRepository repository;
    @Mock
    private DrugRepository drugRepository;

    @InjectMocks
    private VaccinationService vaccinationService;

    @Test
    void create_withoutDrugCode_skipsStock() {
        Vaccination vac = new Vaccination();
        vac.setDogCode("D1");
        vac.setVaccinationDate(LocalDate.now());
        when(repository.save(any(Vaccination.class))).thenAnswer(inv -> inv.getArgument(0));

        vaccinationService.create(vac);

        verify(drugRepository, never()).findByCode(anyString());
    }

    @Test
    void create_withVaccineCode_deductsStock() {
        Drug v = Drug.builder().code("VAC1").name("Rabies").quantity(5).type(DrugType.VACCINE).unit("lọ").build();
        Vaccination vac = Vaccination.builder()
                .dogCode("D1")
                .vaccinationDate(LocalDate.now())
                .drugCodeStr("VAC1")
                .build();
        when(drugRepository.findByCode("VAC1")).thenReturn(Optional.of(v));
        when(drugRepository.save(any(Drug.class))).thenAnswer(inv -> inv.getArgument(0));
        when(repository.save(any(Vaccination.class))).thenAnswer(inv -> inv.getArgument(0));

        vaccinationService.create(vac);

        verify(drugRepository).save(argThat(d -> d.getQuantity() == 4));
    }

    @Test
    void create_vaccineOutOfStock_throws() {
        Drug v = Drug.builder().code("VAC1").quantity(0).type(DrugType.VACCINE).build();
        Vaccination vac = new Vaccination();
        vac.setDrugCodeStr("VAC1");
        vac.setDogCode("D1");
        vac.setVaccinationDate(LocalDate.now());
        when(drugRepository.findByCode("VAC1")).thenReturn(Optional.of(v));
        assertThrows(RuntimeException.class, () -> vaccinationService.create(vac));
    }

    @Test
    void create_vaccineNotFound_throws() {
        Vaccination vac = new Vaccination();
        vac.setDrugCodeStr("X");
        vac.setDogCode("D1");
        vac.setVaccinationDate(LocalDate.now());
        when(drugRepository.findByCode("X")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> vaccinationService.create(vac));
    }

    @Test
    void getAll_getByDogCode_getById() {
        Vaccination v = new Vaccination();
        when(repository.findAll()).thenReturn(List.of(v));
        when(repository.findByDogCodeOrderByVaccinationDateDesc("D1")).thenReturn(List.of(v));
        when(repository.findById(1)).thenReturn(Optional.of(v));

        assertEquals(1, vaccinationService.getAll().size());
        assertEquals(1, vaccinationService.getByDogCode("D1").size());
        assertSame(v, vaccinationService.getById(1));
    }

    @Test
    void getById_notFound_throws() {
        when(repository.findById(1)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> vaccinationService.getById(1));
    }

    @Test
    void update_success() {
        Vaccination existing = new Vaccination();
        existing.setDogCode("D1");
        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(any(Vaccination.class))).thenAnswer(inv -> inv.getArgument(0));
        Vaccination patch = new Vaccination();
        patch.setDogCode("D2");
        patch.setVaccinationDate(LocalDate.of(2026, 1, 1));
        patch.setVeterinarian("V");
        patch.setTrainer("T");
        patch.setDrugCodeStr("VAC1");
        patch.setTargetDisease("Dại");
        patch.setNextDueDate(LocalDate.of(2027, 1, 1));
        patch.setNote("ok");

        Vaccination out = vaccinationService.update(1, patch);

        assertEquals("D2", out.getDogCode());
        assertEquals("Dại", out.getTargetDisease());
    }
}
