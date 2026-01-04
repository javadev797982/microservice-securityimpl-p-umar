package com.microservicesecurityimplementation.client;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import com.microservicesecurityimplementation.payload.User;


@FeignClient(name = "AUTHSERVICE-SECURITY")
public interface AuthServiceFeignClient {
//this method is exactly the same as it comes from authservice controller
	//bcz below url is secured, we r using token with the authorization
    @GetMapping("/api/v1/auth/get-user")
    User getUserByUserName(@RequestParam("username") String username, @RequestHeader("Authorization") String token);
}
