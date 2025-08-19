package com.lostark.test.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/test1")
    public ResponseEntity<Test> test1() {
        Test test = new Test(1111, "성공했음");
        return ResponseEntity.ok(test);
    }

    @GetMapping("/api/test2")
    public ResponseEntity<Test> test2() {
        Test test = new Test(1111, "성공했음");
        return ResponseEntity.ok(test);
    }

    @GetMapping("/api/test3")
    public ResponseEntity<Test> test3() {
        Test test = new Test(1111, "성공했음");
        return ResponseEntity.ok(test);
    }
}
