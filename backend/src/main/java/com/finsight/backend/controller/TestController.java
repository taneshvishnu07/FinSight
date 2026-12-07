package com.finsight.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Small endpoint used to check that JWT authentication works.
 */
@RestController
@RequestMapping("/api/test")
public class TestController {

    /**
     * Returns a message only when a valid JWT is supplied.
     */
    @GetMapping("/protected")
    public String protectedEndpoint() {

        return "JWT authentication successful!";
    }
}