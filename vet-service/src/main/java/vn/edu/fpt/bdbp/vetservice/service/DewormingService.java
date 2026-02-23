package vn.edu.fpt.bdbp.vetservice.service;

import vn.edu.fpt.bdbp.vetservice.entity.Deworming;

import java.util.List;

public interface DewormingService {

    Deworming create(Deworming deworming);

    Deworming update(Integer id, Deworming deworming);

    Deworming getById(Integer id);

    List<Deworming> getAll();

    List<Deworming> getByDogCode(String dogCode);

    void delete(Integer id);
}