package com.gaia3d.app.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class APIController {

	@GetMapping("/health")
	public ResponseEntity<HealthResponse> health() {
		return ResponseEntity.ok(
				new HealthResponse("UP", LocalDateTime.now())
		);
	}

	record HealthResponse(String status, LocalDateTime timestamp) {
	}

}
