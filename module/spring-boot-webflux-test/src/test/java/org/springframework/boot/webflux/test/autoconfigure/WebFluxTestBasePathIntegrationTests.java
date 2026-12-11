/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.boot.webflux.test.autoconfigure;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestComponent;
import org.springframework.context.annotation.Import;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Integration tests for a mock WebFlux server with a configured base path.
 */
@WebFluxTest(controllers = WebFluxTestBasePathIntegrationTests.PathController.class,
		properties = "spring.webflux.base-path=api/v2/")
@Import(WebFluxTestBasePathIntegrationTests.PathController.class)
class WebFluxTestBasePathIntegrationTests {

	@Autowired
	private WebTestClient webTestClient;

	@Test
	void requestUnderBasePathIncludesContextPath() {
		this.webTestClient.get().uri("/api/v2/test").exchange().expectStatus().isOk().expectBody(String.class)
			.isEqualTo("/api/v2");
	}

	@Test
	void requestWithoutBasePathIsNotFound() {
		this.webTestClient.get().uri("/test").exchange().expectStatus().isNotFound();
	}

	@RestController
	@TestComponent
	static class PathController {

		@GetMapping("/test")
		String contextPath(ServerHttpRequest request) {
			return request.getPath().contextPath().value();
		}

	}

}
