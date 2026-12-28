package com.Gtech.api_gateway.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/gateway")
public class TestController {
    @GetMapping(value = "/message")
    public String message(){
        return "API Gateway Working ";
    }
}
//http://localhost:8080 -->Gateway
//8081-->inventory-service
//
//localhost:8080/inventory/test-->
