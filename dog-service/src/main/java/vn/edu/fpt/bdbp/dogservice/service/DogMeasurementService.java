package vn.edu.fpt.bdbp.dogservice.service;

import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementCreateDto;
import vn.edu.fpt.bdbp.dogservice.dto.DogMeasurementResponseDto;

import java.util.List;

public interface DogMeasurementService {

    DogMeasurementResponseDto addMeasurement(String dogCode, DogMeasurementCreateDto dto);

    List<DogMeasurementResponseDto> getMeasurementsByDogCode(String dogCode);
}
