package vn.edu.fpt.bdbp.trainningservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import vn.edu.fpt.bdbp.common.constants.CommonConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;
import vn.edu.fpt.bdbp.trainningservice.config.FeignConfig;
import vn.edu.fpt.bdbp.trainningservice.dto.UserHistoryLogRequest;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
@FeignClient(name = "auth-service",configuration = FeignConfig.class)
public interface UserHistoryClient {

    @PostMapping(CommonConstants.API_USER_HISTORY + "/log")
    ApiResponse<String> log(@RequestBody UserHistoryLogRequest request);
}