package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.repository.MajorRepository;
import vn.edu.fpt.bdbp.trainningservice.service.MajorService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MajorServiceImpl implements MajorService {

    private final MajorRepository repository;

    // Tạo mới một chuyên ngành
    @Override
    public Major create(String name) {
        Major m = new Major();
        m.setName(name);
        return repository.save(m);
    }

    // Lấy toàn bộ danh sách chuyên ngành
    @Override
    public List<Major> getAll() {
        return repository.findAll();
    }

    // Lấy danh sách chuyên ngành có phân trang và tìm kiếm theo từ khóa
    @Override
    public Page<Major> getAll(String search, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        if (search != null && !search.trim().isEmpty()) {
            return repository.findAllAndSearch(search, pageable);
        }
        return repository.findAll(pageable);
    }

    // Cập nhật tên chuyên ngành theo ID
    @Override
    public Major update(Long id, String name) {
        Major m = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chuyên ngành!"));
        m.setName(name);
        return repository.save(m);
    }
}