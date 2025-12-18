package com.insurance.healthinc.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.insurance.healthinc.dto.HealthInsuranceRequestDTO;
import com.insurance.healthinc.feign.AIServiceClient;

@RestController
@RequestMapping("/api/health")
public class HealthInsuranceController {

	private final AIServiceClient aiServiceClient;
	private final ObjectMapper objectMapper;

	public HealthInsuranceController(AIServiceClient aiServiceClient, ObjectMapper objectMapper) {
		this.aiServiceClient = aiServiceClient;
		this.objectMapper = objectMapper;
	}

	@PostMapping("/get-recommendation")
	public ResponseEntity<Map<String, Object>> getHealthRecommendation(@RequestBody HealthInsuranceRequestDTO requestDTO) {
		try {
			System.out.println("reached health controller");
			HashMap<String, Object> userInputMap = (HashMap<String, Object>) objectMapper.convertValue(requestDTO,
					Map.class);

			HashMap<String, Object> aiResponse = (HashMap<String, Object>) aiServiceClient
					.getRecommendation(userInputMap);

			return ResponseEntity.ok(aiResponse);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
		}
	}
}
