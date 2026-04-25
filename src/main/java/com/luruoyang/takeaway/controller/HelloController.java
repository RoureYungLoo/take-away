package com.luruoyang.takeaway.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class HelloController {

    @GetMapping("/hello/{msg}")
    public ResponseEntity<String> hello(@PathVariable("msg") String msg) {
        log.warn("msg is :{}", msg);
        return ResponseEntity.ok(msg);
    }
}
