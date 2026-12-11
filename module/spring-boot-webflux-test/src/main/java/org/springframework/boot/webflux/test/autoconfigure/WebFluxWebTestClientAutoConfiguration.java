/*
 * Copyright and licensing information for this source code can be found in
 * the NOTICE and LICENSE files distributed with this project.
 */

package org.springframework.boot.webflux.test.autoconfigure;

import java.util.Map;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.webflux.autoconfigure.WebFluxProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.http.server.reactive.ContextPathCompositeHandler;
import org.springframework.test.web.reactive.server.MockServerConfigurer;
import org.springframework.util.StringUtils;
import org.springframework.web.server.adapter.WebHttpHandlerBuilder;

/**
 * Auto-configuration for applying WebFlux settings to the mock server.
 */
@AutoConfiguration
final class WebFluxWebTestClientAutoConfiguration {

	@Bean
	MockServerConfigurer webFluxMockServerConfigurer(ObjectProvider<WebFluxProperties> properties) {
		return new MockServerConfigurer() {

			@Override
			public void beforeServerCreated(WebHttpHandlerBuilder builder) {
				WebFluxProperties webFluxProperties = properties.getIfAvailable();
				String basePath = (webFluxProperties != null) ? webFluxProperties.getBasePath() : null;
				if (StringUtils.hasText(basePath)) {
					builder.httpHandlerDecorator((handler) -> new ContextPathCompositeHandler(Map.of(basePath, handler)));
				}
			}

		};
	}

}
