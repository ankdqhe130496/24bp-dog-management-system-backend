package vn.edu.fpt.bdbp.vetservice.service;

import vn.edu.fpt.bdbp.vetservice.entity.Vaccination;

import java.util.List;

public interface VaccinationService {

    Vaccination create(Vaccination vaccination);

    Vaccination update(Integer id, Vaccination vaccination);

    Vaccination getById(Integer id);

    List<Vaccination> getAll();

    List<Vaccination> getByDogCode(String dogCode);

    void delete(Integer id);
}