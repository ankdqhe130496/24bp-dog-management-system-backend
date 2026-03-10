package vn.edu.fpt.bdbp.common.dto;

import vn.edu.fpt.bdbp.common.util.ResponseCode;

/**
 *
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 *  *
 */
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
