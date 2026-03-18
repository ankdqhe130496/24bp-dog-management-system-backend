package vn.edu.fpt.bdbp.trainningservice.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.client.UserHistoryClient;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
import vn.edu.fpt.bdbp.trainningservice.entity.Subject;
import vn.edu.fpt.bdbp.trainningservice.service.SubjectService;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;
    private final UserHistoryClient historyClient;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> create(@RequestBody Subject request,
                                                 HttpServletRequest http) {

        String username = http.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        Subject s = subjectService.create(request.getName(), request.isCommon());

        historyClient.log(new UserHistoryLogRequest(
                username, "CREATE_SUBJECT", "Tạo môn học", true, "SUCCESS"
        ));

        return ResponseEntity.ok(ApiResponse.success(s));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(subjectService.getAll()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> update(@PathVariable Long id,
                                                 @RequestBody Subject request,
                                                 HttpServletRequest http) {

        String username = http.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        Subject s = subjectService.update(id, request.getName(), request.isCommon());

        historyClient.log(new UserHistoryLogRequest(
                username, "UPDATE_SUBJECT", "Cập nhật môn học", true, "SUCCESS"
        ));

        return ResponseEntity.ok(ApiResponse.success(s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> delete(@PathVariable Long id,
                                                 HttpServletRequest http) {

        String username = http.getHeader(CommonConstants.HEADER_X_USERNAME_KEY);

        subjectService.delete(id);

        historyClient.log(new UserHistoryLogRequest(
                username, "DELETE_SUBJECT", "Xóa môn học", true, "SUCCESS"
        ));

        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }
}