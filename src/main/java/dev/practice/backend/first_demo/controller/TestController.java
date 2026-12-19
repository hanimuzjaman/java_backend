package dev.practice.backend.first_demo.controller;

import dev.practice.backend.first_demo.dto.HelloRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @PostMapping("/hello")
    public ResponseEntity<String> hello(@RequestBody HelloRequest request){
        String response = "Hello " + request.name();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}
