package vn.edu.fpt.bdbp.trainningservice.service;

import vn.edu.fpt.bdbp.trainningservice.dto.TermSubjectDTO;
import java.util.List;

public interface TermSubjectService {
    List<TermSubjectDTO> getAll();
    TermSubjectDTO create(TermSubjectDTO dto);
    TermSubjectDTO update(Integer id, TermSubjectDTO dto);
    TermSubjectDTO getById(Integer id);
    List<TermSubjectDTO> getByTermCode(Integer termCode);
    void delete(Integer id);
}
