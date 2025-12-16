package com.banking.account_service.feign_clients;


import com.banking.account_service.config.FeignClientConfig;
import com.banking.account_service.dto.CustomerProfileResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name= "onboarding-service",
        url = "${onboarding.service.url}",
        configuration = FeignClientConfig.class
)
public interface CustomerClient {

    @GetMapping("/api/v1/customer/{customerId}")
    CustomerProfileResponse getCustomerProfile(@PathVariable Integer customerId);
}
