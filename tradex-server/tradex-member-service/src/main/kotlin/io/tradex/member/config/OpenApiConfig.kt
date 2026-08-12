package io.tradex.member.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {
    @Bean
    fun memberOpenAPI(): OpenAPI =
        OpenAPI().info(
            Info()
                .title("TradeX Member Service API")
                .description("회원 정보(PII 암호화) 프로비저닝 내부 API")
                .version("v1"),
        )
}
