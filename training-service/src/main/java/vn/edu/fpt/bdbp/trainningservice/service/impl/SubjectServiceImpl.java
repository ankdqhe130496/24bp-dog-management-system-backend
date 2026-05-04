package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.repository.SubjectRepository;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository repository;
    private final MessageUtil messageUtil;

    // Tạo mới một môn học vào hệ thống
    @Override
    public Subject create(SubjectRequest request) {
        Subject s = new Subject();
        s.setName(request.getName());
        s.setDescription(request.getDescription());
        return repository.save(s);
    }

    // Cập nhật thông tin tên và mô tả của môn học hiện có
    @Override
    public Subject update(Long subjectId, SubjectRequest request) {
        Subject s = getOrThrow(subjectId);
        s.setName(request.getName());
        s.setDescription(request.getDescription());
        return repository.save(s);
    }

    // Xóa vĩnh viễn môn học theo ID
    @Override
    public void delete(Long id) {
        repository.delete(getOrThrow(id));
    }

    // Lấy toàn bộ danh sách môn học không phân trang
    @Override
    public List<Subject> getAll() {
        return repository.findAll();
    }

    // Truy vấn danh sách môn học có hỗ trợ tìm kiếm và phân trang
    @Override
    public Page<Subject> getAll(String search,int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        if (search != null && !search.trim().isEmpty()) {
            return repository.findAllAndSearch(search, pageable);
        }
        return repository.findAll(pageable);
    }

    // Tìm kiếm thông tin chi tiết một môn học theo ID
    @Override
    public Subject findById(Long id) {
        return getOrThrow(id);
    }

    // Hàm bổ trợ để tìm kiếm môn học hoặc ném ngoại lệ nếu không tìm thấy
    private Subject getOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BadRequestException(messageUtil.getMessage(MessageConstants.SUBJECT_NOT_EXIST)));
    }
}