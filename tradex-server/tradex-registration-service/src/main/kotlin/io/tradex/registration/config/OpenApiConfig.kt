package io.tradex.registration.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {
    @Bean
    fun registrationOpenAPI(): OpenAPI =
        OpenAPI().info(
            Info()
                .title("TradeX Registration Service API")
                .description("회원가입 Saga 오케스트레이션 API")
                .version("v1"),
        )
}
