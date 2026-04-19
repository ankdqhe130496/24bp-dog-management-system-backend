package vn.edu.fpt.bdbp.dogservice.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.dogservice.dto.DogResponseDto;
import vn.edu.fpt.bdbp.dogservice.entity.Dog;
import vn.edu.fpt.bdbp.dogservice.mapper.DogMapper;
import vn.edu.fpt.bdbp.dogservice.repository.DogRepository;
import vn.edu.fpt.bdbp.dogservice.service.FeedingPlanService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DogServiceImplTest {

    @Mock
    private DogRepository dogRepository;
    @Mock
    private FeedingPlanService feedingPlanService;
    @Mock
    private DogMapper dogMapper;

    private DogServiceImpl dogService;

    @BeforeEach
    void setUp() {
        dogService = new DogServiceImpl(
                dogRepository,
                null,
                null,
                null,
                null,
                feedingPlanService,
                dogMapper,
                null);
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
        when(dogMapper.entityToResponseDto(dog)).thenReturn(new DogResponseDto());
        when(feedingPlanService.resolveCurrentPlanForDog(eq("D001"), any())).thenReturn(null);

        DogResponseDto result = dogService.getByDogCode("D001");

        assertNotNull(result);
        verify(dogRepository).findByDogCode("D001");
    }
}
