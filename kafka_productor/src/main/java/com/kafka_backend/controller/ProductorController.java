package com.kafka_backend.controller;

import com.kafka_backend.service.ProductorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/producer")
public class ProductorController {

    private final ProductorService productorService;

    @PostMapping
    public ResponseEntity<?> sendMessage (@RequestBody String message){
        productorService.sendMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
