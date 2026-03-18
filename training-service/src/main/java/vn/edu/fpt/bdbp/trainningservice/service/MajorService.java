package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.entity.Major;

import java.util.List;

public interface MajorService {
    Major create(String name);

    List<Major> getAll();
}
