package com.example.demo.config;

import com.example.demo.security.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Autowired
	private JwtFilter jwtFilter;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.csrf(cs -> cs.disable())

				.authorizeHttpRequests(auth -> auth

						.requestMatchers("/", "/home", "/login", "/register", "/users/login", "/users/register",
								"/questions/**", "/answers/**", "/chat/**", "/admin/login", "/admin/register",
								"/css/**", "/js/**", "/images/**")
						.permitAll()

						.requestMatchers("/api/admin/**", "/questions/approve/**", "/questions/reject/**",
								"/answers/approve/**", "/answers/reject/**")
						.authenticated()

						.anyRequest().permitAll())

				.sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}
