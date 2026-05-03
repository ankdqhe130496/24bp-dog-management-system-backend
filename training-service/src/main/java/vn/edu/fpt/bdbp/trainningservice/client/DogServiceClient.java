package vn.edu.fpt.bdbp.trainningservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import vn.edu.fpt.bdbp.trainningservice.config.FeignConfig;

@FeignClient(name = "dog-service", configuration = FeignConfig.class)
public interface DogServiceClient {
    @PatchMapping("/api/v1/dogs/{dogCode}/major-sync")
    void syncDogMajorAndStatus(
            @PathVariable("dogCode") String dogCode,
            @RequestParam("majorName") String majorName,
            @RequestParam("newStatusId") Long newStatusId
    );
}