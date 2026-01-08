package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class GatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayApplication.class, args);
	}

	@Bean
	public RouteLocator userTodoRouteConfig(RouteLocatorBuilder routeLocatorBuilder) {
		return routeLocatorBuilder.routes()
				.route(p-> p
					.path("/gateway/**")
					.filters(f->f.rewritePath("/gateway/(?<segment>.*)","/${segment}")
							.addResponseHeader("X-Response-time", LocalDateTime.now().toString())
							.circuitBreaker(config -> config.setName("todoCircuitBreaker")
									.setFallbackUri("forward:/contactSupport")))
						.uri("lb://USERTODO")
				).build();
	}

}
