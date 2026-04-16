package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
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
    public ResponseEntity<ApiResponse<Page<Major>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
    ) {
        Page<Major> majorPage = service.getAll(search, page, size);
        return ResponseEntity.ok(ApiResponse    .success(majorPage));
    }

    @GetMapping("/{majorId}/subjects")
    public ResponseEntity<ApiResponse<?>> getTemplateSubjects(@PathVariable Long majorId) {
        List<MajorSubjectTemplate> templates = templateRepository.findByMajorId(majorId);
        List<SubjectResponse> response = templates.stream().map(t -> {
            SubjectResponse res = Mapper.toSubjectResponse(t.getSubject());
            res.setWeight(t.getWeight());
            return res;
        }).toList();

        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('MAJOR_UPDATE')")
    public ResponseEntity<ApiResponse<Major>> update(@PathVariable Long id,
                                                     @RequestBody Major request,
                                                     HttpServletRequest http) {
        String username = http.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        Major m = service.update(id, request.getName());

        historyClient.log(username, "UPDATE_MAJOR", "Cập nhật chuyên ngành", true, "Thành công");
        return ResponseEntity.ok(ApiResponse.success(m));
    }
}