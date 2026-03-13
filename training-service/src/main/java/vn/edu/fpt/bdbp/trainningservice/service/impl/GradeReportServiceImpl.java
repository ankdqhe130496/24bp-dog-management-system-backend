package vn.edu.fpt.bdbp.trainningservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.trainningservice.entity.GradeReport;
import vn.edu.fpt.bdbp.trainningservice.entity.Mark;
import vn.edu.fpt.bdbp.trainningservice.entity.MarkItem;
import vn.edu.fpt.bdbp.trainningservice.repository.GradeReportRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.MarkItemRepository;
import vn.edu.fpt.bdbp.trainningservice.repository.MarkRepository;
import vn.edu.fpt.bdbp.trainningservice.service.GradeReportService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GradeReportServiceImpl implements GradeReportService {

    private final GradeReportRepository repository;
    private final MarkItemRepository markItemRepository;
    private final MarkRepository markRepository;

    @Override
    public GradeReport create(GradeReport gradeReport) {
        return repository.save(gradeReport);
    }

    @Override
    public List<GradeReport> getAll() {
        return repository.findAll();
    }

    @Override
    public GradeReport getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Khong tim thay bang diem voi ID: " + id));
    }

    @Override
    public GradeReport update(Integer id, GradeReport gradeReport) {
        GradeReport existing = getById(id);
        existing.setDogCode(gradeReport.getDogCode());
        existing.setTermSubjectId(gradeReport.getTermSubjectId());
        existing.setFinalScore(gradeReport.getFinalScore());
        return repository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public GradeReport calculateFinalScore(Integer gradeReportId) {
        GradeReport report = getById(gradeReportId);

        // 1. Lấy tất cả trọng số (MarkItem) của bảng điểm này
        List<MarkItem> items = markItemRepository.findByGradeReportId(gradeReportId);

        double weightedSum = 0.0;
        int totalWeight = 0;

        for (MarkItem item : items) {
            // 2. Tìm con điểm (Mark) tương ứng với đầu điểm này
            List<Mark> marks = markRepository.findByScoreItemId(item.getId());
            if (!marks.isEmpty()) {
                // Lấy con điểm đầu tiên (giả định 1 đầu điểm chỉ có 1 con điểm thực tế)
                weightedSum += marks.get(0).getScore() * item.getWeight();
                totalWeight += item.getWeight();
            }
        }

        // 3. Tính trung bình (chia cho 100 hoặc tổng weight thực tế)
        if (totalWeight > 0) {
            report.setFinalScore(weightedSum / totalWeight);
        } else {
            report.setFinalScore(0.0);
        }

        return repository.save(report);
    }
}