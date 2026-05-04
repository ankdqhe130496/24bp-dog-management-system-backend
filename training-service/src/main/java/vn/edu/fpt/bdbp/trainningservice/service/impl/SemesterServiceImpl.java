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

@Service
@RequiredArgsConstructor
public class SemesterServiceImpl implements SemesterService {

    private final SemesterRepository semesterRepository;
    private final MessageUtil messageUtil;

    // Tạo mới một kì học
    @Override
    public Semester create(String name, LocalDate startDate, LocalDate endDate) {
        Semester s = new Semester();
        s.setName(name);
        s.setStartDate(startDate);
        s.setEndDate(endDate);
        return semesterRepository.save(s);
    }

    // Cập nhật thông tin kì học theo ID
    @Override
    public Semester update(Long id, String name, LocalDate startDate, LocalDate endDate) {
        Semester s = getOrThrow(id);
        s.setName(name);
        s.setStartDate(startDate);
        s.setEndDate(endDate);
        return semesterRepository.save(s);
    }

    // Xóa kì học khỏi hệ thống
    @Override
    public void delete(Long id) {
        semesterRepository.delete(getOrThrow(id));
    }

    // Lấy danh sách tất cả kì học
    @Override
    public List<Semester> getAll() {
        return semesterRepository.findAll();
    }

    // Lấy thông tin chi tiết một kì học theo ID
    @Override
    public Semester getById(Long id) {
        return getOrThrow(id);
    }

    // Hàm hỗ trợ tìm kiếm kì học hoặc ném lỗi nếu không tồn tại
    private Semester getOrThrow(Long id) {
        return semesterRepository.findById(id)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SEMESTER_NOT_EXIST)));
    }
}