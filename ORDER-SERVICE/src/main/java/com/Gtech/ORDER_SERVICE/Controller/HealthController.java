package com.Gtech.ORDER_SERVICE.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class HealthController {
    private final RestClient  restClient;

    public HealthController(RestClient restClient) {
        this.restClient = restClient;
    }
    @GetMapping("/test")
    public ResponseEntity<String> getHealthStatus(){
        return ResponseEntity.ok("Order Service Working ");
    }
    @GetMapping("/test-inventory")
    public ResponseEntity<String> getInventoryStatus(){
        String response=restClient.get().uri("http://localhost:8088/inventory-service/test").retrieve().body(String.class);
        return ResponseEntity.ok(response);
    }
}
