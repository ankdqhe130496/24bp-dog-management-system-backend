package vn.edu.fpt.bdbp.trainningservice.security;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.common.util.ResponseCode;
import vn.edu.fpt.bdbp.trainningservice.service.HistoryLogService;
import vn.edu.fpt.bdbp.trainningservice.util.MessageUtil;
import vn.edu.fpt.bdbp.trainningservice.util.TrainingServiceUtil;

@RestControllerAdvice
@RequiredArgsConstructor
@Slf4j
public class GlobalExceptionHandler {

    private final HistoryLogService historyLogService;
    private final MessageUtil messageUtil;
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFound(NotFoundException ex,
                                                         HttpServletRequest request) {
        String username = TrainingServiceUtil.getUsername(request);
        historyLogService.log(username, "NOT_FOUND", request.getRequestURI(), false, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ResponseCode.NOT_FOUND, ex.getMessage()));
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<?>> handleBadRequest(BadRequestException ex,
                                                           HttpServletRequest request) {
        String username = TrainingServiceUtil.getUsername(request);
        historyLogService.log(username, "BAD_REQUEST", request.getRequestURI(), false, ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ResponseCode.BAD_REQUEST, ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleException(Exception ex,
                                                          HttpServletRequest request) {

        String username = TrainingServiceUtil.getUsername(request);
        historyLogService.log(username, "SYSTEM_ERROR", request.getRequestURI(), false, ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error(ResponseCode.ERROR, messageUtil.getMessage(CommonMessageConstants.INTERNAL_ERROR)));
    }

}