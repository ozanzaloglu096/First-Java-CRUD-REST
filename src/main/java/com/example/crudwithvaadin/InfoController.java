package com.example.crudwithvaadin;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/info - public endpoint (no authentication) with basic application information.
 * Values come from src/main/resources/application.properties.
 */
@RestController
public class InfoController {

	private final String studentId;
	private final String applicationName;
	private final String version;

	public InfoController(@Value("${app.student-id}") String studentId,
			@Value("${app.name}") String applicationName,
			@Value("${app.version}") String version) {
		this.studentId = studentId;
		this.applicationName = applicationName;
		this.version = version;
	}

	@GetMapping("/api/info")
	public Map<String, String> info() {
		Map<String, String> body = new LinkedHashMap<>();
		body.put("studentId", studentId);
		body.put("applicationName", applicationName);
		body.put("version", version);
		return body;
	}

}
