package org.example.ssakssakmeal.Security

import org.example.ssakssakmeal.userIO.auth.oauth2.JwtAuthFilter
import org.example.ssakssakmeal.userIO.auth.oauth2.JwtUtil
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.CorsConfigurationSource
import org.springframework.web.cors.UrlBasedCorsConfigurationSource
import java.util.Arrays


@EnableWebSecurity
@Configuration
class SecurityConfig(
    private val jwtProvider: JwtUtil
) {
    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        return http
            .csrf { it.disable() }
            .formLogin { it.disable() }
            .httpBasic { it.disable() }
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) }
            .authorizeHttpRequests {
                it.requestMatchers("/auth/**").permitAll()
                //it.requestMatchers("/index.html").permitAll()
                //it.requestMatchers("/login/**").permitAll()
                .requestMatchers("/swagger", "/swagger-ui.html", "/swagger-ui/**", "/api-docs", "/api-docs/**", "/v3/api-docs/**").permitAll()
                it.requestMatchers("/index.html","/management/**").permitAll()
                .anyRequest().authenticated()
            }
            .addFilterBefore(JwtAuthFilter(jwtProvider), UsernamePasswordAuthenticationFilter::class.java)
            .build()
    }
    //@Bean
    fun corsConfigurationSource(): CorsConfigurationSource {
        val configuration = CorsConfiguration()

        // **중요:** allowCredentials(true)와 함께 "http://localhost:3000"와 같이 정확한 출처를 명시해야 합니다.
        // 개발 환경에서만 테스트용으로 패턴을 사용할 수 있지만, 보안 및 브라우저 호환성을 위해 구체적인 Origin을 권장합니다.
        // 만약 모든 출처를 허용하고 싶다면 아래와 같이 설정하고 프론트엔드 URL이 정해지면 변경하세요.
        configuration.allowedOriginPatterns = listOf("*") // allowedOrigins 대신 Pattern 사용

        configuration.allowedMethods = listOf("GET", "POST", "PUT", "DELETE", "OPTIONS")
        configuration.allowedHeaders = listOf("*")
        configuration.allowCredentials = true // 자격 증명 허용 (중요)
        configuration.maxAge = 3600L

        val source = UrlBasedCorsConfigurationSource()
        source.registerCorsConfiguration("/**", configuration)
        return source
    }
}