package com.demo.producer.controller;

import com.demo.producer.Service.PublishMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class PublishController {

    private final PublishMessage publishMessage;

    @GetMapping("/msg")
    public ResponseEntity<String> sendMsg(){
        publishMessage.sendMessage();
        return ResponseEntity.status(200).body("Message published");
    }

}
