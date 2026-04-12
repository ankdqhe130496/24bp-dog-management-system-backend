package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.dto.SubjectResponse;
import vn.edu.fpt.bdbp.trainningservice.entity.Major;
import vn.edu.fpt.bdbp.trainningservice.entity.MajorSubjectTemplate;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.repository.MajorSubjectTemplateRepository;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.service.MajorService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageConstants;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;
import vn.edu.fpt.bdbp.trainningservice.util.Mapper;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_TRAINING_MAJOR)
@RequiredArgsConstructor
public class MajorController {

    private final MajorService service;
    private final HistoryLogService historyClient;
    private final MessageUtil messageUtil;
    private final MajorSubjectTemplateRepository templateRepository;

    @PostMapping
    @PreAuthorize("hasAuthority('MAJOR_CREATE')")
    public ResponseEntity<ApiResponse<Major>> create(@RequestBody Major request,
                                                             HttpServletRequest http) {

        String username = http.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        Major m = service.create(request.getName());
        historyClient.log(
                username,
                "CREATE_MAJOR",
                messageUtil.getMessage(MessageConstants.MAJOR_CREATE_ACTION),
                true,
                messageUtil.getMessage(MessageConstants.MAJOR_CREATE_SUCCESS));
        return ResponseEntity.ok(ApiResponse.success(m));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('MAJOR_VIEW')")
    public ResponseEntity<ApiResponse<?>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/{majorId}/subjects")
    public ResponseEntity<ApiResponse<?>> getTemplateSubjects(@PathVariable Long majorId) {
        // Gọi bảng Template mới
        List<MajorSubjectTemplate> templates = templateRepository.findByMajorId(majorId);

        // Map sang DTO để trả về FE (giống cái hình bạn gửi)
        List<SubjectResponse> response = templates.stream().map(t -> {
            SubjectResponse res = Mapper.toSubjectResponse(t.getSubject());
            res.setWeight(t.getWeight());
            return res;
        }).toList();

        return ResponseEntity.ok(ApiResponse.success(response));
    }
}