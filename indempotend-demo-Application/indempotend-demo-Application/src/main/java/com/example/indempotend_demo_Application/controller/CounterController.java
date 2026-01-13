package com.example.indempotend_demo_Application.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/counter")
public class CounterController {

    private int counter = 0;

    // NON-IDEMPOTENT (POST)
    @PostMapping("/increment")
    public int increment() {
        counter++;
        return counter;
    }

    // IDEMPOTENT (PUT)
    @PutMapping("/set/{value}")
    public int setCounter(@PathVariable int value) {
        counter = value;
        return counter;
    }

    // IDEMPOTENT (GET)
    @GetMapping
    public int getCounter() {
        return counter;
    }

    // IDEMPOTENT (DELETE)
    @DeleteMapping
    public String reset() {
        counter = 0;
        return "Counter reset";
    }
}
