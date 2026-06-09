
package com.example.aigenerator.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.example.aigenerator.dto.EmailRequest;


@Service
public class EmailService {

	@Value("${openrouter.api.key}")
	private String apiKey;

	@Value("${openrouter.url}")
	private String apiUrl;

	public String generateEmail(EmailRequest request) throws InterruptedException {

		String prompt = buildPrompt(request);

		HttpHeaders headers = new HttpHeaders();

		headers.setContentType(MediaType.APPLICATION_JSON);

		headers.setBearerAuth(apiKey);

		Map<String, Object> requestBody = Map.of("model", "openai/gpt-oss-20b:free", "messages",
				List.of(Map.of("role", "user", "content", prompt)));

		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

		RestTemplate restTemplate = new RestTemplate();

		try {

			ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, entity, String.class);

			return response.getBody();

		} catch (HttpClientErrorException.TooManyRequests e) {

			return "AI service temporarily unavailable. Please try again in a few minutes.";
		}

	}

	private String buildPrompt(EmailRequest request) {

		return String.format("""
				Generate a professional email.

				Email Type: %s

				Purpose: %s

				Leave Days: %d

				Tone: %s

				Return only the email.
				""", request.getEmailType(), request.getPurpose(), request.getDays(), request.getTone());
	}
}
