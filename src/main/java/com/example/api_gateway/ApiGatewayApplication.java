package com.example.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayApplication {

	public static void main(String[] args) {

        SpringApplication.run(ApiGatewayApplication.class, args);
	}
}
@RestController
class FallbackController{
    @GetMapping("/fallback/user-service")
    public Mono<String> userServiceFallback(){
        return Mono.just("User service is unavailable. Try again later.");
    }
    @GetMapping("/fallback/notificatin-service")
    public Mono<String> notificationServiceFallback(){
        return Mono.just("Notification service is unavailable. Try again later.");
    }
}
