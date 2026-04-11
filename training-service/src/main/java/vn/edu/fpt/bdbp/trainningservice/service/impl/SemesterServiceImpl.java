package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.trainningservice.dto.SemesterRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Semester;
import vn.edu.fpt.bdbp.trainningservice.repository.SemesterRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SemesterService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.time.LocalDate;
import java.util.List;

/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@Service
@RequiredArgsConstructor
public class SemesterServiceImpl implements SemesterService {

    private final SemesterRepository semesterRepository;
    private final MessageUtil messageUtil;

    @Override
    public Semester create(String name, LocalDate startDate, LocalDate endDate) {
        Semester s = new Semester();
        s.setName(name);
        s.setStartDate(startDate);
        s.setEndDate(endDate);
        return semesterRepository.save(s);
    }

    @Override
    public Semester update(Long id, String name, LocalDate startDate, LocalDate endDate) {
        Semester s = getOrThrow(id);
        s.setName(name);
        s.setStartDate(startDate);
        s.setEndDate(endDate);
        return semesterRepository.save(s);
    }

    @Override
    public void delete(Long id) {
        semesterRepository.delete(getOrThrow(id));
    }

    @Override
    public List<Semester> getAll() {
        return semesterRepository.findAll();
    }

    @Override
    public Semester getById(Long id) {
        return getOrThrow(id);
    }

    private Semester getOrThrow(Long id) {
        return semesterRepository.findById(id)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SEMESTER_NOT_EXIST)));
    }
}