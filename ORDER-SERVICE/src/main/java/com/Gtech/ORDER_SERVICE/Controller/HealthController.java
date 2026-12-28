package com.Gtech.ORDER_SERVICE.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/order")
public class HealthController {
    @GetMapping("/test")
    public ResponseEntity<String> getHealthStatus(){
        return ResponseEntity.ok("Order Service Working ");
    }
}
