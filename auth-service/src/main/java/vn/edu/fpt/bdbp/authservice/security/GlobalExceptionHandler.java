package vn.edu.fpt.bdbp.authservice.security;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import vn.edu.fpt.bdbp.authservice.service.UserHistoryService;
import vn.edu.fpt.bdbp.authservice.util.MessageConstants;
import vn.edu.fpt.bdbp.authservice.util.MessageUtil;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.exception.BadRequestException;
import vn.edu.fpt.bdbp.common.exception.NotFoundException;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

@RestControllerAdvice
@RequiredArgsConstructor
@Slf4j
public class GlobalExceptionHandler {

    private final UserHistoryService historyLogService;
    private final MessageUtil messageUtil;


    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFound(NotFoundException ex,
                                                         HttpServletRequest request) {
        String username = getUsername(request);
        historyLogService.log(username, "NOT_FOUND", request.getRequestURI(), false, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(ResponseCode.NOT_FOUND, ex.getMessage()));
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<?>> handleBadRequest(BadRequestException ex,
                                                           HttpServletRequest request) {
        String username = getUsername(request);
        historyLogService.log(username, "BAD_REQUEST", request.getRequestURI(), false, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ResponseCode.BAD_REQUEST, ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleException(Exception ex,
                                                          HttpServletRequest request) {
        String username = getUsername(request);
        historyLogService.log(username, "SYSTEM_ERROR", request.getRequestURI(), false, ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error(ResponseCode.ERROR, messageUtil.getMessage(CommonMessageConstants.INTERNAL_ERROR)));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        String username = getUsername(request);
        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .orElse("VALIDATION_ERROR");
        historyLogService.log(username, "VALIDATION_ERROR", request.getRequestURI(), false, message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ResponseCode.BAD_REQUEST, message));
    }

    private String getUsername(HttpServletRequest request) {
        String user = request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        return (user != null && !user.isBlank()) ? user : ConfigConstants.ANONYMOUS;
    }
}