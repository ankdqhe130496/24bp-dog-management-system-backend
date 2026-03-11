package vn.edu.fpt.bdbp.dogservice.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.common.util.ResponseCode;

/**
 * Xử lý exception toàn cục: RuntimeException → 400 BAD_REQUEST với message.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Bắt RuntimeException, trả về 400 và message trong ApiResponse.error. */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Void>> handleRuntime(RuntimeException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(
                        ResponseCode.BAD_REQUEST,
                        e.getMessage()
                ));
    }
}
