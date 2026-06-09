package com.example.aigenerator.controller;

import org.springframework.web.bind.annotation.*;

import com.example.aigenerator.dto.EmailRequest;
import com.example.aigenerator.service.EmailService;

@RestController
@RequestMapping("/api/email")
public class EmailController {

	private final EmailService emailService;

	public EmailController(EmailService emailService) {
		this.emailService = emailService;
	}

	@PostMapping("/generate")
	public String generateEmail(@RequestBody EmailRequest request) throws InterruptedException {

		return emailService.generateEmail(request);
	}
}