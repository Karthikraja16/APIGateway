package com.elplastics.api_gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fallback")
public class FallbackController {
@GetMapping("/auth")
public String authFallback() {
	return "Auth service unavailable. Please try again later.";
}
@GetMapping("/hr")
public String hrFallback() {
	return "HR service unavailable. Please try again later.";
}
}
