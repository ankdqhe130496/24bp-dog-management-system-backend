package vn.edu.fpt.bdbp.authservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import vn.edu.fpt.bdbp.authservice.config.FeignConfig;
import vn.edu.fpt.bdbp.authservice.dto.UnitDTO;
import vn.edu.fpt.bdbp.common.constants.ApiConstants;
import vn.edu.fpt.bdbp.common.constants.CommonMessageConstants;
import vn.edu.fpt.bdbp.common.dto.ApiResponse;

@FeignClient(name = "unit-service", configuration = FeignConfig.class)
public interface UnitClient {

    @GetMapping(ApiConstants.API_PREFIX + "/units/{id}")
    ApiResponse<UnitDTO> getUnitById(@PathVariable("id") Long id);
}
