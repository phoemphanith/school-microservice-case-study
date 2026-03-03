package phanith.study.microservice.cloud_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRoutesConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("STUDENT-SERVICE", r -> r
                        .path("/student/**")
                        .uri("lb://STUDENT-SERVICE"))
                .route("SCHOOL-SERVICE", r -> r
                        .path("/school/**")
                        .uri("lb://SCHOOL-SERVICE"))
                .build();
    }
}