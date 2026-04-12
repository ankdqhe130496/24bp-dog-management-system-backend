package vn.edu.fpt.bdbp.common.dto;

import vn.edu.fpt.bdbp.common.util.ResponseCode;

public record ApiResponse<T>(
        boolean success,
        ResponseCode code,
        String message,
        T data
) {

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, ResponseCode.SUCCESS, "OK", data);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, ResponseCode.SUCCESS, message, data);
    }

    public static <T> ApiResponse<T> error(ResponseCode code, String message) {
        return new ApiResponse<>(false, code, message, null);
    }
}
