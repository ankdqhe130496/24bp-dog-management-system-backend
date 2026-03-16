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
    public List<GradeReport> getAll(String keyword) {
        List<GradeReport> reports;
        if (keyword != null && !keyword.trim().isEmpty()) {
            reports = repository.findByDogCodeContainingAndIsActiveTrue(keyword);
        } else {
            reports = repository.findAllByIsActiveTrue();
        }
        reports.forEach(this::calculateInternal);
        return reports;
    }

    @Override
    public GradeReport getById(Integer id) {
        GradeReport report = repository.findById(id)
                .filter(GradeReport::getIsActive)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bảng điểm!"));

        calculateInternal(report);
        return report;
    }

    @Override
    public GradeReport update(Integer id, GradeReport gradeReport) {
        GradeReport existing = getById(id);
        existing.setDogCode(gradeReport.getDogCode());
        existing.setTermSubjectId(gradeReport.getTermSubjectId());
        existing.setFinalScore(gradeReport.getFinalScore());
        return repository.save(existing);
    }

    private void calculateInternal(GradeReport report) {
        List<MarkItem> items = markItemRepository.findByGradeReportIdAndIsActiveTrue(report.getId());

        double weightedSum = 0.0;
        int totalWeight = 0;

        for (MarkItem item : items) {
            List<Mark> marks = markRepository.findByScoreItemIdAndIsActiveTrue(item.getId());

            if (!marks.isEmpty()) {
                weightedSum += marks.get(0).getScore() * item.getWeight();
                totalWeight += item.getWeight();
            }
        }

        if (totalWeight > 0) {
            double finalScore = weightedSum / totalWeight;
            report.setFinalScore(Math.round(finalScore * 100.0) / 100.0);
            repository.save(report);
        }
    }
    @Override
    public void delete(Integer id) {
        GradeReport report = getById(id);
        report.setIsActive(false);
        repository.save(report);
    }
}