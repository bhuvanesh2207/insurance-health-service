package com.insurance.healthinc.feign;

import java.util.HashMap;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("AI-SERVICE")
public interface AIServiceClient {
	
	  @PostMapping("/api/ai/recommendation")
	    Map<String, Object> getRecommendation(@RequestBody HashMap<String, Object> userInput);
}
