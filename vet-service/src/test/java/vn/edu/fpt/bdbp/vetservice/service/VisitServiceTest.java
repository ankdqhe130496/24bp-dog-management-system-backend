package vn.edu.fpt.bdbp.vetservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.vetservice.entity.*;
import vn.edu.fpt.bdbp.vetservice.repository.DiseaseDictionaryRepository;
import vn.edu.fpt.bdbp.vetservice.repository.DrugRepository;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;
import vn.edu.fpt.bdbp.vetservice.repository.VisitRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VisitServiceTest {

    @Mock
    private VisitRepository repository;
    @Mock
    private MedicalRecordRepository medicalRecordRepository;
    @Mock
    private DrugRepository drugRepository;
    @Mock
    private DiseaseDictionaryRepository diseaseDictionaryRepository;

    @InjectMocks
    private VisitService visitService;

    @Test
    void getAll_delegates() {
        when(repository.findAll()).thenReturn(List.of());
        assertTrue(visitService.getAll().isEmpty());
    }

    @Test
    void getById_notFound_throws() {
        when(repository.findById(1)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> visitService.getById(1));
    }

    @Test
    void create_medicalRecordMissing_throws() {
        Visit v = new Visit();
        v.setMedicalRecord(null);
        assertThrows(RuntimeException.class, () -> visitService.create(v));
    }

    @Test
    void create_medicalRecordNotInDb_throws() {
        MedicalRecord ref = new MedicalRecord();
        ref.setId(1);
        Visit v = new Visit();
        v.setMedicalRecord(ref);
        when(medicalRecordRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> visitService.create(v));
    }

    @Test
    void create_success_noPrescriptions_updatesRecordHealth() {
        MedicalRecord ref = new MedicalRecord();
        ref.setId(1);
        ref.setCurrentHealthStatus("KHỎE_MẠNH");
        Visit v = new Visit();
        v.setMedicalRecord(ref);
        v.setVeterinarian("Dr");
        when(medicalRecordRepository.findById(1)).thenReturn(Optional.of(ref));
        when(repository.save(any(Visit.class))).thenAnswer(inv -> {
            Visit saved = inv.getArgument(0);
            saved.setId(10);
            saved.setVisitDate(LocalDate.now());
            return saved;
        });
        when(medicalRecordRepository.save(any(MedicalRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        Visit out = visitService.create(v);

        assertNotNull(out.getId());
        verify(medicalRecordRepository).save(argThat(r -> "ĐANG_ĐIỀU_TRỊ".equals(r.getCurrentHealthStatus())));
    }

    @Test
    void create_withPrescription_deductsStock() {
        MedicalRecord ref = new MedicalRecord();
        ref.setId(1);
        ref.setCurrentHealthStatus("ĐANG_ĐIỀU_TRỊ");
        Drug drug = Drug.builder().code("RX1").name("Med").quantity(10).type(DrugType.TREATMENT).unit("v").build();
        PrescriptionRecord p = new PrescriptionRecord();
        p.setDrugCode("RX1");
        p.setQuantity(2);
        List<PrescriptionRecord> presc = new ArrayList<>();
        presc.add(p);
        Visit v = new Visit();
        v.setMedicalRecord(ref);
        v.setVeterinarian("Dr");
        v.setPrescriptions(presc);
        when(medicalRecordRepository.findById(1)).thenReturn(Optional.of(ref));
        when(drugRepository.findByCode("RX1")).thenReturn(Optional.of(drug));
        when(drugRepository.save(any(Drug.class))).thenAnswer(inv -> inv.getArgument(0));
        when(repository.save(any(Visit.class))).thenAnswer(inv -> {
            Visit sv = inv.getArgument(0);
            sv.setId(5);
            sv.setVisitDate(LocalDate.now());
            return sv;
        });
        when(medicalRecordRepository.save(any(MedicalRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        visitService.create(v);

        verify(drugRepository).save(argThat(d -> d.getQuantity() == 8));
    }

    @Test
    void create_drugNotFound_throws() {
        MedicalRecord ref = new MedicalRecord();
        ref.setId(1);
        PrescriptionRecord p = new PrescriptionRecord();
        p.setDrugCode("X");
        p.setQuantity(1);
        Visit v = new Visit();
        v.setMedicalRecord(ref);
        v.setVeterinarian("Dr");
        v.setPrescriptions(List.of(p));
        when(medicalRecordRepository.findById(1)).thenReturn(Optional.of(ref));
        when(drugRepository.findByCode("X")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> visitService.create(v));
    }

    @Test
    void create_insufficientStock_throws() {
        MedicalRecord ref = new MedicalRecord();
        ref.setId(1);
        Drug drug = Drug.builder().code("RX1").name("Med").quantity(1).type(DrugType.TREATMENT).build();
        PrescriptionRecord p = new PrescriptionRecord();
        p.setDrugCode("RX1");
        p.setQuantity(5);
        Visit v = new Visit();
        v.setMedicalRecord(ref);
        v.setVeterinarian("Dr");
        v.setPrescriptions(List.of(p));
        when(medicalRecordRepository.findById(1)).thenReturn(Optional.of(ref));
        when(drugRepository.findByCode("RX1")).thenReturn(Optional.of(drug));
        assertThrows(RuntimeException.class, () -> visitService.create(v));
    }

    @Test
    void create_skipsInvalidPrescriptionLines() {
        MedicalRecord ref = new MedicalRecord();
        ref.setId(1);
        ref.setCurrentHealthStatus("ĐANG_ĐIỀU_TRỊ");
        PrescriptionRecord bad = new PrescriptionRecord();
        bad.setDrugCode(null);
        bad.setQuantity(1);
        Visit v = new Visit();
        v.setMedicalRecord(ref);
        v.setVeterinarian("Dr");
        v.setPrescriptions(new ArrayList<>(List.of(bad)));
        when(medicalRecordRepository.findById(1)).thenReturn(Optional.of(ref));
        when(repository.save(any(Visit.class))).thenAnswer(inv -> {
            Visit sv = inv.getArgument(0);
            sv.setId(1);
            sv.setVisitDate(LocalDate.now());
            return sv;
        });
        when(medicalRecordRepository.save(any(MedicalRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        visitService.create(v);

        verify(drugRepository, never()).findByCode(anyString());
    }

    @Test
    void create_resolvesDiseaseDictionary() {
        MedicalRecord ref = new MedicalRecord();
        ref.setId(1);
        ref.setCurrentHealthStatus("ĐANG_ĐIỀU_TRỊ");
        DiseaseDictionary ddRef = new DiseaseDictionary();
        ddRef.setId(9);
        Visit v = new Visit();
        v.setMedicalRecord(ref);
        v.setVeterinarian("Dr");
        v.setDiseaseDictionary(ddRef);
        DiseaseDictionary resolved = new DiseaseDictionary();
        resolved.setId(9);
        when(medicalRecordRepository.findById(1)).thenReturn(Optional.of(ref));
        when(diseaseDictionaryRepository.findById(9)).thenReturn(Optional.of(resolved));
        when(repository.save(any(Visit.class))).thenAnswer(inv -> {
            Visit sv = inv.getArgument(0);
            sv.setId(2);
            sv.setVisitDate(LocalDate.now());
            return sv;
        });
        when(medicalRecordRepository.save(any(MedicalRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        Visit out = visitService.create(v);

        assertEquals(resolved, out.getDiseaseDictionary());
    }

    @Test
    void update_syncsLastVisit() {
        MedicalRecord mr = new MedicalRecord();
        mr.setId(1);
        mr.setDogCode("DOG");
        Visit existing = new Visit();
        existing.setId(3);
        existing.setMedicalRecord(mr);
        existing.setVisitDate(LocalDate.of(2026, 1, 1));
        existing.setVeterinarian("A");
        when(repository.findById(3)).thenReturn(Optional.of(existing));
        when(repository.save(any(Visit.class))).thenAnswer(inv -> inv.getArgument(0));
        when(medicalRecordRepository.save(any(MedicalRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        Visit patch = new Visit();
        patch.setVisitDate(LocalDate.of(2026, 2, 1));
        patch.setVeterinarian("B");
        patch.setDiseaseName("flu");
        patch.setSymptoms("s");
        patch.setNote("n");
        patch.setSurgicalProcedure("stitch");

        visitService.update(3, patch);

        verify(medicalRecordRepository).save(argThat(r -> LocalDate.of(2026, 2, 1).equals(r.getLastVisitDate())));
    }

    @Test
    void delete_notFound_throws() {
        when(repository.existsById(1)).thenReturn(false);
        assertThrows(RuntimeException.class, () -> visitService.delete(1));
    }

    @Test
    void delete_success() {
        when(repository.existsById(1)).thenReturn(true);
        visitService.delete(1);
        verify(repository).deleteById(1);
    }
}
