package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.BreedingReadinessUpdateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogHistoryResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogUpdateDto;
import vn.edu.fpt.bdbp.dogservice.entity.Breed;
import vn.edu.fpt.bdbp.dogservice.entity.Couple;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.entity.DogHistory;
import vn.edu.fpt.bdbp.dogservice.entity.DogStatus;
import vn.edu.fpt.bdbp.dogservice.mapper.DogHistoryMapper;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.BreedRepository;
import vn.edu.fpt.bdbp.dogservice.repository.CoupleRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogHistoryRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.repository.DogStatusRepository;
import vn.edu.fpt.bdbp.dogservice.service.FeedingPlanService;
import vn.edu.fpt.bdbp.dogservice.util.enums.BreedingReadinessStatus;
import vn.edu.fpt.bdbp.dogservice.util.enums.DogStatusCode;
import vn.edu.fpt.bdbp.dogservice.util.enums.Gender;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class DogServiceImplTest {

    @Mock
    private DogRepository dogRepository;
    @Mock
    private CoupleRepository coupleRepository;
    @Mock
    private DogStatusRepository dogStatusRepository;
    @Mock
    private BreedRepository breedRepository;
    @Mock
    private DogHistoryRepository dogHistoryRepository;
    @Mock
    private FeedingPlanService feedingPlanService;
    @Mock
    private DogMapper dogMapper;
    @Mock
    private DogHistoryMapper dogHistoryMapper;

    private DogServiceImpl dogService;

    @BeforeEach
    void setUp() {
        dogService = new DogServiceImpl(
                dogRepository,
                coupleRepository,
                dogStatusRepository,
                breedRepository,
                dogHistoryRepository,
                feedingPlanService,
                dogMapper,
                dogHistoryMapper);
        when(dogHistoryMapper.createHistoryEntity(any(), any(), any(), any(), any(), any(), any()))
                .thenReturn(new DogHistory());
        when(dogMapper.entityToResponseDto(any(Dog.class))).thenReturn(new DogResponseDto());
        when(feedingPlanService.resolveCurrentPlanForDog(anyString(), any())).thenReturn(null);
    }

    @Test
    void getByDogCode_notFound_throwsBadRequest() {
        when(dogRepository.findByDogCode("X")).thenReturn(null);

        BadRequestException ex = assertThrows(BadRequestException.class, () -> dogService.getByDogCode("X"));
        assertTrue(ex.getMessage().contains("X"));
    }

    @Test
    void getByDogCode_found_returnsDto() {
        Dog dog = new Dog();
        dog.setDogCode("D001");

        when(dogRepository.findByDogCode("D001")).thenReturn(dog);

        DogResponseDto result = dogService.getByDogCode("D001");

        assertNotNull(result);
        verify(dogRepository).findByDogCode("D001");
    }

    @Test
    void getAllDog_mapsEach() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        when(dogRepository.findAll()).thenReturn(List.of(dog));

        assertEquals(1, dogService.getAllDog().size());
    }

    @Test
    void searchDogs_delegates() {
        when(dogRepository.searchDogs(isNull(), isNull(), isNull(), isNull(), isNull(), isNull(), isNull()))
                .thenReturn(Collections.emptyList());
        assertTrue(dogService.searchDogs(null, null, null, null, null, null, null, null, null).isEmpty());
    }

    @Test
    void searchDogs_usesDogCode_whenKeywordEmpty() {
        when(dogRepository.searchDogs(eq("DOG-001"), isNull(), isNull(), isNull(), isNull(), isNull(), isNull()))
                .thenReturn(Collections.emptyList());
        assertTrue(dogService.searchDogs(null, "DOG-001", null, null, null, null, null, null, null).isEmpty());
        verify(dogRepository).searchDogs(eq("DOG-001"), isNull(), isNull(), isNull(), isNull(), isNull(), isNull());
    }

    @Test
    void searchDogs_resolvesDogStatusString_toStatusId() {
        DogStatus st = new DogStatus();
        st.setId(5L);
        st.setStatusName(DogStatusCode.BREEDING.getLabel());
        when(dogStatusRepository.findByStatusName(DogStatusCode.BREEDING.getLabel())).thenReturn(Optional.of(st));
        when(dogRepository.searchDogs(isNull(), eq(5L), isNull(), isNull(), isNull(), isNull(), isNull()))
                .thenReturn(Collections.emptyList());

        assertTrue(dogService.searchDogs(null, null, null, null, "BREEDING", null, null, null, null).isEmpty());
        verify(dogRepository).searchDogs(isNull(), eq(5L), isNull(), isNull(), isNull(), isNull(), isNull());
    }

    @Test
    void getDogHistory_maps() {
        DogHistory h = new DogHistory();
        when(dogHistoryRepository.findByDog_DogCodeOrderByCreatedDateDesc("D1")).thenReturn(List.of(h));
        when(dogHistoryMapper.entityToResponseDto(h)).thenReturn(new DogHistoryResponseDto());

        assertEquals(1, dogService.getDogHistory("D1").size());
    }

    @Test
    void searchDogHistory_delegates() {
        when(dogHistoryRepository.search(eq("D1"), isNull(), isNull(), isNull(), isNull()))
                .thenReturn(Collections.emptyList());
        assertTrue(dogService.searchDogHistory("D1", null, null, null, null).isEmpty());
    }

    @Test
    void getBreedingReadinessOptions_nonEmpty() {
        assertFalse(dogService.getBreedingReadinessOptions().isEmpty());
    }

    @Test
    void createDog_blankUnit_throws() {
        DogCreateDto dto = minimalCreateDto();
        dto.setUnitCode(" ");
        dto.setUnitName("U");
        assertThrows(BadRequestException.class, () -> dogService.createDog(dto));
    }

    @Test
    void createDog_duplicateDogCode_throws() {
        DogCreateDto dto = minimalCreateDto();
        when(dogRepository.findByDogCode("D1")).thenReturn(new Dog());
        assertThrows(BadRequestException.class, () -> dogService.createDog(dto));
    }

    @Test
    void createDog_dogStatusNotFound_throws() {
        DogCreateDto dto = minimalCreateDto();
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> dogService.createDog(dto));
    }

    @Test
    void createDog_coupleNotFound_throws() {
        DogCreateDto dto = minimalCreateDto();
        dto.setCoupleId(9L);
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(statusBreeding()));
        when(coupleRepository.findById(9L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> dogService.createDog(dto));
    }

    @Test
    void createDog_breedNotFound_throws() {
        DogCreateDto dto = minimalCreateDto();
        dto.setBreedId(99L);
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(statusBreeding()));
        when(breedRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> dogService.createDog(dto));
    }

    @Test
    void createDog_maleWithBreedingReadinessReady_throws() {
        DogCreateDto dto = minimalCreateDto();
        dto.setGender(Gender.MALE);
        dto.setBreedingReadiness(BreedingReadinessStatus.READY);
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(statusBreeding()));
        Dog mapped = new Dog();
        mapped.setDogCode("D1");
        mapped.setGender(Gender.MALE);
        mapped.setDogStatus(statusBreeding());
        when(dogMapper.createDtoToNewEntity(eq(dto), any(), isNull(), isNull())).thenReturn(mapped);
        assertThrows(BadRequestException.class, () -> dogService.createDog(dto));
    }

    @Test
    void createDog_success_savesAndReturns() {
        DogCreateDto dto = minimalCreateDto();
        when(dogRepository.findByDogCode("D1")).thenReturn(null, stubDogForResponse("D1"));
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(statusBreeding()));
        Dog mapped = new Dog();
        mapped.setDogCode("D1");
        mapped.setGender(Gender.MALE);
        mapped.setDogStatus(statusBreeding());
        when(dogMapper.createDtoToNewEntity(eq(dto), any(), isNull(), isNull())).thenReturn(mapped);
        when(dogRepository.save(any(Dog.class))).thenAnswer(inv -> inv.getArgument(0));

        DogResponseDto out = dogService.createDog(dto);

        assertNotNull(out);
        verify(dogRepository).save(any(Dog.class));
        verify(dogHistoryRepository).save(any(DogHistory.class));
    }

    @Test
    void updateDog_notFound_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        assertThrows(BadRequestException.class, () -> dogService.updateDog("D1", minimalUpdateDto()));
    }

    @Test
    void updateDog_death_throws() {
        Dog dog = aliveDogForUpdate("D1");
        dog.setDeath(true);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        assertThrows(BadRequestException.class, () -> dogService.updateDog("D1", minimalUpdateDto()));
    }

    @Test
    void updateDog_statusNotFound_throws() {
        Dog dog = aliveDogForUpdate("D1");
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> dogService.updateDog("D1", minimalUpdateDto()));
    }

    @Test
    void updateDog_birthDateChange_throws() {
        Dog dog = aliveDogForUpdate("D1");
        dog.setBirthDate(LocalDate.of(2020, 1, 1));
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(statusBreeding()));
        DogUpdateDto dto = minimalUpdateDto();
        dto.setBirthDate(LocalDate.of(2021, 1, 1));
        assertThrows(BadRequestException.class, () -> dogService.updateDog("D1", dto));
    }

    @Test
    void updateDog_birthPlaceChange_throws() {
        Dog dog = aliveDogForUpdate("D1");
        dog.setBirthPlace("HN");
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(statusBreeding()));
        DogUpdateDto dto = minimalUpdateDto();
        dto.setBirthPlace("SG");
        assertThrows(BadRequestException.class, () -> dogService.updateDog("D1", dto));
    }

    @Test
    void updateDog_invalidStatusTransition_throws() {
        Dog dog = aliveDogForUpdate("D1");
        dog.setDogStatus(statusPuppy());
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(dogStatusRepository.findById(6L)).thenReturn(Optional.of(statusDisqualified()));
        DogUpdateDto dto = minimalUpdateDto();
        dto.setDogStatusId(6L);
        assertThrows(BadRequestException.class, () -> dogService.updateDog("D1", dto));
    }

    @Test
    void updateDog_coupleNotFound_throws() {
        Dog dog = aliveDogForUpdate("D1");
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(statusBreeding()));
        DogUpdateDto dto = minimalUpdateDto();
        dto.setCoupleId(99L);
        when(coupleRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> dogService.updateDog("D1", dto));
    }

    @Test
    void updateDog_noEffectiveChange_returnsWithoutPersist() {
        Dog dog = aliveDogForUpdate("D1");
        dog.setGender(Gender.MALE);
        dog.setBreedingReadiness(BreedingReadinessStatus.NOT_APPLICABLE);
        dog.setDogStatus(statusBreeding());
        when(dogRepository.findByDogCode("D1")).thenReturn(dog, dog);
        when(dogStatusRepository.findById(5L)).thenReturn(Optional.of(statusBreeding()));
        DogUpdateDto dto = minimalUpdateDto();
        dto.setBreedingReadiness(null);
        doNothing().when(dogMapper).applyUpdateDtoToEntity(any(), any(), any(), any(), any());

        DogResponseDto out = dogService.updateDog("D1", dto);

        assertNotNull(out);
        verify(dogRepository, never()).save(any());
        verify(dogHistoryRepository, never()).save(any(DogHistory.class));
    }

    @Test
    void updateDogStatus_missingStatusId_throws() {
        DogUpdateDto dto = new DogUpdateDto();
        assertThrows(BadRequestException.class, () -> dogService.updateDogStatus("D1", dto));
    }

    @Test
    void updateDogStatus_dogNotFound_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        DogUpdateDto dto = minimalUpdateDto();
        assertThrows(BadRequestException.class, () -> dogService.updateDogStatus("D1", dto));
    }

    @Test
    void updateDogStatus_sameStatus_returnsWithoutSave() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        DogStatus st = statusBreeding();
        dog.setDogStatus(st);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        DogUpdateDto dto = minimalUpdateDto();
        dto.setDogStatusId(st.getId());

        dogService.updateDogStatus("D1", dto);

        verify(dogRepository, never()).save(any());
        verify(dogHistoryRepository, never()).save(any(DogHistory.class));
    }

    @Test
    void updateDogStatus_death_throws() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        dog.setDeath(true);
        dog.setDogStatus(statusBreeding());
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        DogUpdateDto dto = minimalUpdateDto();
        dto.setDogStatusId(99L);
        when(dogStatusRepository.findById(99L)).thenReturn(Optional.of(statusPuppy()));
        assertThrows(BadRequestException.class, () -> dogService.updateDogStatus("D1", dto));
    }

    @Test
    void updateDogCouple_notFound_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        assertThrows(BadRequestException.class, () -> dogService.updateDogCouple("D1", 1L));
    }

    @Test
    void updateDogCouple_death_throws() {
        Dog dog = new Dog();
        dog.setDogCode("D1");
        dog.setDeath(true);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        assertThrows(BadRequestException.class, () -> dogService.updateDogCouple("D1", 1L));
    }

    @Test
    void updateDogCouple_coupleNotFound_throws() {
        Dog dog = aliveDogForUpdate("D1");
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        when(coupleRepository.findById(8L)).thenReturn(Optional.empty());
        assertThrows(BadRequestException.class, () -> dogService.updateDogCouple("D1", 8L));
    }

    @Test
    void updateBreedingReadiness_notFound_throws() {
        when(dogRepository.findByDogCode("D1")).thenReturn(null);
        BreedingReadinessUpdateDto dto = new BreedingReadinessUpdateDto();
        dto.setBreedingReadiness(BreedingReadinessStatus.READY);
        assertThrows(BadRequestException.class, () -> dogService.updateBreedingReadiness("D1", dto));
    }

    @Test
    void updateBreedingReadiness_death_throws() {
        Dog dog = new Dog();
        dog.setDeath(true);
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        BreedingReadinessUpdateDto dto = new BreedingReadinessUpdateDto();
        dto.setBreedingReadiness(BreedingReadinessStatus.READY);
        assertThrows(BadRequestException.class, () -> dogService.updateBreedingReadiness("D1", dto));
    }

    @Test
    void updateBreedingReadiness_notEligibleMale_throws() {
        Dog dog = new Dog();
        dog.setGender(Gender.MALE);
        dog.setDeath(false);
        dog.setDogStatus(statusBreeding());
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        BreedingReadinessUpdateDto dto = new BreedingReadinessUpdateDto();
        dto.setBreedingReadiness(BreedingReadinessStatus.READY);
        assertThrows(BadRequestException.class, () -> dogService.updateBreedingReadiness("D1", dto));
    }

    @Test
    void updateBreedingReadiness_invalidEnum_throws() {
        Dog dog = new Dog();
        dog.setGender(Gender.FEMALE);
        dog.setDeath(false);
        dog.setDogStatus(statusBreeding());
        when(dogRepository.findByDogCode("D1")).thenReturn(dog);
        BreedingReadinessUpdateDto dto = new BreedingReadinessUpdateDto();
        dto.setBreedingReadiness(BreedingReadinessStatus.NOT_APPLICABLE);
        assertThrows(BadRequestException.class, () -> dogService.updateBreedingReadiness("D1", dto));
    }

    @Test
    void listFemaleBreedingReadyForMale_maleNotFound_throws() {
        when(dogRepository.findByDogCode("X")).thenReturn(null);
        assertThrows(BadRequestException.class, () -> dogService.listFemaleBreedingReadyForMale("X"));
    }

    @Test
    void listFemaleBreedingReadyForMale_notMale_throws() {
        Dog male = new Dog();
        male.setGender(Gender.FEMALE);
        when(dogRepository.findByDogCode("M1")).thenReturn(male);
        assertThrows(BadRequestException.class, () -> dogService.listFemaleBreedingReadyForMale("M1"));
    }

    @Test
    void listFemaleBreedingReadyForMale_death_throws() {
        Dog male = new Dog();
        male.setGender(Gender.MALE);
        male.setDeath(true);
        when(dogRepository.findByDogCode("M1")).thenReturn(male);
        assertThrows(BadRequestException.class, () -> dogService.listFemaleBreedingReadyForMale("M1"));
    }

    @Test
    void listFemaleBreedingReadyForMale_missingDogStatus_throws() {
        Dog male = new Dog();
        male.setGender(Gender.MALE);
        male.setDeath(false);
        when(dogRepository.findByDogCode("M1")).thenReturn(male);
        assertThrows(BadRequestException.class, () -> dogService.listFemaleBreedingReadyForMale("M1"));
    }

    @Test
    void listFemaleBreedingReadyForMale_notBreedingWorkflow_throws() {
        Dog male = new Dog();
        male.setGender(Gender.MALE);
        male.setDeath(false);
        male.setDogStatus(statusPuppy());
        when(dogRepository.findByDogCode("M1")).thenReturn(male);
        assertThrows(BadRequestException.class, () -> dogService.listFemaleBreedingReadyForMale("M1"));
    }

    @Test
    void listFemaleBreedingReadyForMale_success() {
        Dog male = new Dog();
        male.setDogCode("M1");
        male.setGender(Gender.MALE);
        male.setDeath(false);
        DogStatus st = statusBreeding();
        male.setDogStatus(st);

        when(dogRepository.findByDogCode("M1")).thenReturn(male);
        when(dogRepository.findFemaleBreedingReadyByStatus(
                eq(Gender.FEMALE),
                eq(BreedingReadinessStatus.READY),
                eq(st.getId()),
                eq("M1")))
                .thenReturn(Collections.emptyList());

        assertTrue(dogService.listFemaleBreedingReadyForMale("M1").isEmpty());
    }

    private static DogCreateDto minimalCreateDto() {
        DogCreateDto dto = new DogCreateDto();
        dto.setName("n");
        dto.setDogCode("D1");
        dto.setGender(Gender.MALE);
        dto.setDogStatusId(5L);
        dto.setUnitCode("U1");
        dto.setUnitName("Unit");
        return dto;
    }

    private static DogUpdateDto minimalUpdateDto() {
        DogUpdateDto dto = new DogUpdateDto();
        dto.setName("Dog");
        dto.setGender(Gender.MALE);
        dto.setDogStatusId(5L);
        dto.setDeath(false);
        return dto;
    }

    private static Dog aliveDogForUpdate(String code) {
        Dog dog = new Dog();
        dog.setDogCode(code);
        dog.setName("Dog");
        dog.setGender(Gender.MALE);
        dog.setDeath(false);
        dog.setDogStatus(statusBreeding());
        return dog;
    }

    private static Dog stubDogForResponse(String code) {
        Dog d = new Dog();
        d.setDogCode(code);
        d.setDogStatus(statusBreeding());
        return d;
    }

    private static DogStatus statusBreeding() {
        DogStatus s = new DogStatus();
        s.setId(5L);
        s.setStatusName(DogStatusCode.BREEDING.getLabel());
        return s;
    }

    private static DogStatus statusPuppy() {
        DogStatus s = new DogStatus();
        s.setId(10L);
        s.setStatusName(DogStatusCode.PUPPY.getLabel());
        return s;
    }

    private static DogStatus statusDisqualified() {
        DogStatus s = new DogStatus();
        s.setId(11L);
        s.setStatusName(DogStatusCode.DISQUALIFIED.getLabel());
        return s;
    }
}
