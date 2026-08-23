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
                it.requestMatchers("/api/meal/metrics", "/api/meal/metrics/**").permitAll()
                it.requestMatchers("/api/meal/cached", "/api/meal/cached/**").permitAll()
                .anyRequest().authenticated()
            }
            .addFilterBefore(JwtAuthFilter(jwtProvider), UsernamePasswordAuthenticationFilter::class.java)
            .build()
    }
}