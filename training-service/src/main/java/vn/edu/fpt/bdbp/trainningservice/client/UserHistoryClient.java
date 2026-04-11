package vn.edu.fpt.bdbp.trainningservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.config.FeignConfig;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
@FeignClient(name = "auth-service",configuration = FeignConfig.class)
public interface UserHistoryClient {

    @PostMapping(ApiConstants.API_USER_HISTORY + "/log")
    ApiResponse<String> log(@RequestBody UserHistoryLogRequest request);
}