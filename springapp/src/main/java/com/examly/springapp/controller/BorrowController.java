package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    @GetMapping("/{id}")
    public String borrow(@PathVariable Long id) {
        return "Borrow";
    }
}
