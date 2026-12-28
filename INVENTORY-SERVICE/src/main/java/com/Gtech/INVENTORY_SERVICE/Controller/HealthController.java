package com.Gtech.INVENTORY_SERVICE.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class HealthController {
    @GetMapping("/test")
    public ResponseEntity<String> getHealthStatus(){
        return ResponseEntity.ok("Inventory Service Working ");
    }
}
