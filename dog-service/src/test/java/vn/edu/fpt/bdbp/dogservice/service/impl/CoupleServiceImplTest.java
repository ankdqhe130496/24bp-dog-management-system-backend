package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleDogsResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.CoupleResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.mapper.CoupleMapper;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.CoupleStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogStatusCode;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;
import vn.edu.fpt.bdbp.dogservice.util.enums.ParentSource;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class CoupleServiceImplTest {

    @Mock
    private CoupleRepository coupleRepository;
    @Mock
    private DogRepository dogRepository;
    @Mock
    private CoupleMapper coupleMapper;
    @Mock
    private DogMapper dogMapper;

    @InjectMocks
    private CoupleServiceImpl coupleService;

    @Test
    void createCouple_dadNotFound_throws() {
        when(dogRepository.findByDogCode("DAD")).thenReturn(null);
        CoupleCreateDto dto = dto();
        assertThrows(BadRequestException.class, () -> coupleService.createCouple(dto));
    }

    @Test
    void createCouple_success() {
        Dog dad = maleAlive();
        Dog mom = femaleAlive();
        when(dogRepository.findByDogCode("DAD")).thenReturn(dad);
        when(dogRepository.findByDogCode("MOM")).thenReturn(mom);
        when(dogRepository.countSharedAncestorsWithinGenerations(eq("DAD"), eq("MOM"), eq(3))).thenReturn(0L);

        Couple entity = new Couple();
        Couple saved = new Couple();
        saved.setId(1L);
        when(coupleMapper.createDtoToNewEntity(any())).thenReturn(entity);
        when(coupleRepository.save(entity)).thenReturn(saved);
        when(coupleMapper.entityToResponseDto(saved)).thenReturn(new CoupleResponseDto());

        assertNotNull(coupleService.createCouple(dto()));
    }

    @Test
    void getBreedingMaleDogs_filters() {
        Dog d = new Dog();
        d.setDogStatus(statusBreeding());
        when(dogRepository.findAliveByGenderAndOptionalBreedAndKeyword(eq(Gender.MALE), isNull(), isNull()))
                .thenReturn(List.of(d));
        when(dogMapper.entityToResponseDto(d)).thenReturn(new DogResponseDto());

        assertEquals(1, coupleService.getBreedingMaleDogs(null, null).size());
    }

    @Test
    void createCouple_momNotFound_throws() {
        when(dogRepository.findByDogCode("DAD")).thenReturn(maleAlive());
        when(dogRepository.findByDogCode("MOM")).thenReturn(null);
        assertThrows(BadRequestException.class, () -> coupleService.createCouple(dto()));
    }

    @Test
    void createCouple_dadDeath_throws() {
        Dog dad = maleAlive();
        dad.setDeath(true);
        when(dogRepository.findByDogCode("DAD")).thenReturn(dad);
        when(dogRepository.findByDogCode("MOM")).thenReturn(femaleAlive());
        assertThrows(BadRequestException.class, () -> coupleService.createCouple(dto()));
    }

    @Test
    void createCouple_momDeath_throws() {
        Dog mom = femaleAlive();
        mom.setDeath(true);
        when(dogRepository.findByDogCode("DAD")).thenReturn(maleAlive());
        when(dogRepository.findByDogCode("MOM")).thenReturn(mom);
        assertThrows(BadRequestException.class, () -> coupleService.createCouple(dto()));
    }

    @Test
    void createCouple_wrongDadGender_throws() {
        Dog dad = femaleAlive();
        dad.setDogCode("DAD");
        when(dogRepository.findByDogCode("DAD")).thenReturn(dad);
        when(dogRepository.findByDogCode("MOM")).thenReturn(femaleAlive());
        assertThrows(BadRequestException.class, () -> coupleService.createCouple(dto()));
    }

    @Test
    void createCouple_wrongMomGender_throws() {
        Dog mom = maleAlive();
        mom.setDogCode("MOM");
        when(dogRepository.findByDogCode("DAD")).thenReturn(maleAlive());
        when(dogRepository.findByDogCode("MOM")).thenReturn(mom);
        assertThrows(BadRequestException.class, () -> coupleService.createCouple(dto()));
    }

    @Test
    void createCouple_inbreeding_throws() {
        when(dogRepository.findByDogCode("DAD")).thenReturn(maleAlive());
        when(dogRepository.findByDogCode("MOM")).thenReturn(femaleAlive());
        when(dogRepository.countSharedAncestorsWithinGenerations(eq("DAD"), eq("MOM"), eq(3))).thenReturn(1L);
        assertThrows(BadRequestException.class, () -> coupleService.createCouple(dto()));
    }

    @Test
    void getByCoupleId_notFound_throws() {
        when(coupleRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> coupleService.getByCoupleId(1L));
    }

    @Test
    void getDogsByCoupleId_success() {
        Couple c = new Couple();
        c.setDadDogCode("DAD");
        c.setMomDogCode("MOM");
        when(coupleRepository.findById(2L)).thenReturn(Optional.of(c));
        when(dogRepository.findChildrenByCoupleReference(
                eq(2L), eq(ParentSource.COUPLE_EVENT), eq("DAD"), eq("MOM")))
                .thenReturn(Collections.emptyList());
        when(coupleMapper.entityAndDogsToResponseDto(eq(c), anyList())).thenReturn(new CoupleDogsResponseDto());

        assertNotNull(coupleService.getDogsByCoupleId(2L));
    }

    @Test
    void updateCoupleStatus_coupleNotFound_throws() {
        when(coupleRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> coupleService.updateCoupleStatus(1L, CoupleStatus.MONITORING));
    }

    @Test
    void updateCoupleStatus_newStatusNull_throws() {
        Couple c = new Couple();
        c.setStatus(CoupleStatus.READY_TO_MATE);
        when(coupleRepository.findById(1L)).thenReturn(Optional.of(c));
        assertThrows(BadRequestException.class, () -> coupleService.updateCoupleStatus(1L, null));
    }

    @Test
    void updateCoupleStatus_currentStatusNull_throws() {
        Couple c = new Couple();
        c.setStatus(null);
        when(coupleRepository.findById(1L)).thenReturn(Optional.of(c));
        assertThrows(BadRequestException.class, () -> coupleService.updateCoupleStatus(1L, CoupleStatus.MONITORING));
    }

    @Test
    void updateCoupleStatus_invalidTransition_throws() {
        Couple c = new Couple();
        c.setStatus(CoupleStatus.READY_TO_MATE);
        when(coupleRepository.findById(1L)).thenReturn(Optional.of(c));
        assertThrows(BadRequestException.class, () -> coupleService.updateCoupleStatus(1L, CoupleStatus.SUCCESS));
    }

    @Test
    void getBreedingFemaleReadyDogs_filtersBreedingWorkflow() {
        Dog d = new Dog();
        d.setDogStatus(statusBreeding());
        when(dogRepository.findAliveFemaleReadyByOptionalBreedAndKeyword(
                eq(Gender.FEMALE), eq(BreedingReadinessStatus.READY), isNull(), isNull()))
                .thenReturn(List.of(d));
        when(dogMapper.entityToResponseDto(d)).thenReturn(new DogResponseDto());

        assertEquals(1, coupleService.getBreedingFemaleReadyDogs(null, null).size());
    }

    @Test
    void getByCoupleId_found_returnsDto() {
        Couple c = new Couple();
        when(coupleRepository.findById(3L)).thenReturn(Optional.of(c));
        when(coupleMapper.entityToResponseDto(c)).thenReturn(new CoupleResponseDto());
        assertNotNull(coupleService.getByCoupleId(3L));
    }

    @Test
    void getAllCouples_maps() {
        Couple c = new Couple();
        when(coupleRepository.findAll()).thenReturn(List.of(c));
        when(coupleMapper.entityToResponseDto(c)).thenReturn(new CoupleResponseDto());
        assertEquals(1, coupleService.getAllCouples().size());
    }

    @Test
    void updateCoupleStatus_validTransition_saves() {
        Couple c = new Couple();
        c.setStatus(CoupleStatus.READY_TO_MATE);
        when(coupleRepository.findById(1L)).thenReturn(Optional.of(c));
        when(coupleRepository.save(c)).thenReturn(c);
        when(coupleMapper.entityToResponseDto(c)).thenReturn(new CoupleResponseDto());

        assertNotNull(coupleService.updateCoupleStatus(1L, CoupleStatus.MONITORING));
        verify(coupleRepository).save(c);
    }

    @Test
    void getBreedingMaleDogs_keywordBlank_normalizedToNull() {
        when(dogRepository.findAliveByGenderAndOptionalBreedAndKeyword(eq(Gender.MALE), isNull(), isNull()))
                .thenReturn(Collections.emptyList());
        assertTrue(coupleService.getBreedingMaleDogs(null, "   ").isEmpty());
        verify(dogRepository).findAliveByGenderAndOptionalBreedAndKeyword(eq(Gender.MALE), isNull(), isNull());
    }

    private static CoupleCreateDto dto() {
        CoupleCreateDto dto = new CoupleCreateDto();
        dto.setDadDogCode("DAD");
        dto.setMomDogCode("MOM");
        dto.setMatingDate(LocalDate.now());
        dto.setStatus(CoupleStatus.READY_TO_MATE);
        return dto;
    }

    private static Dog maleAlive() {
        Dog d = new Dog();
        d.setDogCode("DAD");
        d.setGender(Gender.MALE);
        d.setDeath(false);
        d.setDogStatus(statusBreeding());
        return d;
    }

    private static Dog femaleAlive() {
        Dog d = new Dog();
        d.setDogCode("MOM");
        d.setGender(Gender.FEMALE);
        d.setDeath(false);
        d.setDogStatus(statusBreeding());
        return d;
    }

    private static vn.edu.fpt.bdbp.dogservice.entity.DogStatus statusBreeding() {
        var s = new vn.edu.fpt.bdbp.dogservice.entity.DogStatus();
        s.setId(5L);
        s.setStatusName(DogStatusCode.BREEDING.getLabel());
        return s;
    }
}
