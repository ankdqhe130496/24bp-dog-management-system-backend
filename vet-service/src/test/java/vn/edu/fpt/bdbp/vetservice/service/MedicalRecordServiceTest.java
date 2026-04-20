package vn.edu.fpt.bdbp.vetservice.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.vetservice.dto.MedicalRecordResponse;
import vn.edu.fpt.bdbp.vetservice.entity.MedicalRecord;
import vn.edu.fpt.bdbp.vetservice.entity.PrescriptionRecord;
import vn.edu.fpt.bdbp.vetservice.entity.Visit;
import vn.edu.fpt.bdbp.vetservice.entity.Drug;
import vn.edu.fpt.bdbp.vetservice.entity.DrugType;
import vn.edu.fpt.bdbp.vetservice.repository.MedicalRecordRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicalRecordServiceTest {

    @Mock
    private MedicalRecordRepository repository;

    @InjectMocks
    private MedicalRecordService medicalRecordService;

    private static MedicalRecord baseRecord() {
        MedicalRecord r = new MedicalRecord();
        r.setId(1);
        r.setCode("HS1");
        r.setDogCode("DOG1");
        r.setCurrentHealthStatus("KHỎE_MẠNH");
        r.setCreatedAt(LocalDateTime.now());
        return r;
    }

    @Test
    void create_duplicateCode_throws() {
        MedicalRecord mr = baseRecord();
        when(repository.existsByCode("HS1")).thenReturn(true);
        assertThrows(RuntimeException.class, () -> medicalRecordService.create(mr));
    }

    @Test
    void create_success() {
        MedicalRecord mr = baseRecord();
        when(repository.existsByCode("HS1")).thenReturn(false);
        when(repository.save(any(MedicalRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        MedicalRecord saved = medicalRecordService.create(mr);

        assertNotNull(saved.getCreatedAt());
        verify(repository).save(mr);
    }

    @Test
    void getAll_maps() {
        MedicalRecord r = baseRecord();
        when(repository.findAll()).thenReturn(List.of(r));
        List<MedicalRecordResponse> all = medicalRecordService.getAll();
        assertEquals(1, all.size());
        assertEquals("DOG1", all.get(0).getDogCode());
    }

    @Test
    void getById_notFound_throws() {
        when(repository.findById(1)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> medicalRecordService.getById(1));
    }

    @Test
    void getByCode_notFound_throws() {
        when(repository.findByCode("X")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> medicalRecordService.getByCode("X"));
    }

    @Test
    void getByDogCode_notFound_throws() {
        when(repository.findByDogCode("X")).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> medicalRecordService.getByDogCode("X"));
    }

    @Test
    void update_success() {
        MedicalRecord existing = baseRecord();
        when(repository.findById(1)).thenReturn(Optional.of(existing));
        when(repository.save(any(MedicalRecord.class))).thenAnswer(inv -> inv.getArgument(0));
        MedicalRecord patch = new MedicalRecord();
        patch.setCode("HS1");
        patch.setDogCode("DOG1");
        patch.setCurrentHealthStatus("ĐANG_ĐIỀU_TRỊ");
        patch.setLastVisitDate(LocalDate.now());

        MedicalRecordResponse dto = medicalRecordService.update(1, patch);

        assertEquals("ĐANG_ĐIỀU_TRỊ", dto.getCurrentHealthStatus().name());
    }

    @Test
    void search_blank_returnsAll() {
        MedicalRecord r = baseRecord();
        when(repository.findAll()).thenReturn(List.of(r));
        assertEquals(1, medicalRecordService.search("   ").size());
    }

    @Test
    void search_filters() {
        MedicalRecord a = baseRecord();
        MedicalRecord b = baseRecord();
        b.setId(2);
        b.setCode("OTHER");
        b.setDogCode("DOG2");
        when(repository.findAll()).thenReturn(List.of(a, b));
        List<MedicalRecordResponse> out = medicalRecordService.search("hs1");
        assertEquals(1, out.size());
    }

    @Test
    void getById_withVisitsAndPrescriptions_mapsDrugNames() {
        MedicalRecord r = baseRecord();
        Drug drug = Drug.builder().code("D1").name("Paracetamol").unit("viên").quantity(1).type(DrugType.TREATMENT).build();
        PrescriptionRecord pr = new PrescriptionRecord();
        pr.setId(1);
        pr.setQuantity(1);
        pr.setDrugCode("D1");
        pr.setDrug(drug);
        pr.setDosage("1");
        pr.setUsageRoute("oral");
        pr.setFrequency("2x");
        Visit v = new Visit();
        v.setId(10);
        v.setVisitDate(LocalDate.now());
        v.setVeterinarian("Dr");
        v.setPrescriptions(List.of(pr));
        r.setVisits(List.of(v));
        when(repository.findById(1)).thenReturn(Optional.of(r));

        MedicalRecordResponse dto = medicalRecordService.getById(1);

        assertEquals(1, dto.getTotalVisits());
        assertEquals("Paracetamol", dto.getVisits().get(0).getPrescriptions().get(0).getDrugName());
    }

    @Test
    void getById_prescriptionWithoutDrug_usesPlaceholder() {
        MedicalRecord r = baseRecord();
        PrescriptionRecord pr = new PrescriptionRecord();
        pr.setId(1);
        pr.setQuantity(1);
        pr.setDrugCode("D1");
        Visit v = new Visit();
        v.setId(10);
        v.setVisitDate(LocalDate.now());
        v.setVeterinarian("Dr");
        v.setPrescriptions(List.of(pr));
        r.setVisits(List.of(v));
        when(repository.findById(1)).thenReturn(Optional.of(r));

        MedicalRecordResponse dto = medicalRecordService.getById(1);

        assertEquals("Không xác định", dto.getVisits().get(0).getPrescriptions().get(0).getDrugName());
    }

    @Test
    void updateStatus_success() {
        MedicalRecord r = baseRecord();
        when(repository.findById(1)).thenReturn(Optional.of(r));
        when(repository.save(any(MedicalRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        medicalRecordService.updateStatus(1, "CẦN_THEO_DÕI");

        verify(repository).save(argThat(x -> "CẦN_THEO_DÕI".equals(x.getCurrentHealthStatus())));
    }
}
