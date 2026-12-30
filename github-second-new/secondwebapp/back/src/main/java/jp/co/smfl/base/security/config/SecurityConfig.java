package jp.co.smfl.base.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.http.HttpMethod;
import org.springframework.security.web.AuthenticationEntryPoint;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityConfig {
	private final JwtFilter jwtFilter;
	private final AuthenticationEntryPoint authenticationEntryPoint;
	private final ApiErrorResponseWriter errorResponseWriter;
	
	public SecurityConfig(
			JwtFilter jwtFilter, 
			AuthenticationEntryPoint authenticationEntryPoint,
			ApiErrorResponseWriter errorResponseWriter) {
		this.jwtFilter = jwtFilter;
		this.authenticationEntryPoint = authenticationEntryPoint;
		this.errorResponseWriter = errorResponseWriter;
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable())
		    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		    //.formLogin(AbstractHttpConfigurer::disable)
		    //.httpBasic(AbstractHttpConfigurer::disable)
		    //.logout(AbstractHttpConfigurer::disable)
		    .exceptionHandling(exceptions -> exceptions
		    		.authenticationEntryPoint(authenticationEntryPoint)
		    		.accessDeniedHandler((request, response, exception) -> 
		    		    errorResponseWriter.write(
		    		    		response, 
		    		    		HttpServletResponse.SC_FORBIDDEN, 
		    		    		"You do not have permission to access this resource.", 
		    		    		"FORBIDDEN")))
		    .authorizeHttpRequests(
		    		auth -> auth
		    		//.requestMatchers("/api/**", "/error")
		    		.requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
		    		.requestMatchers(HttpMethod.POST, "/api/auth/refresh").permitAll()
		    		.requestMatchers(HttpMethod.GET, "/api/auth/init").permitAll()
		    		.requestMatchers(HttpMethod.GET, "/api/PDFDownload/init").permitAll()
		    		.requestMatchers(HttpMethod.POST, "/api/PDFDownload/pdfDownload").permitAll()
		    		.requestMatchers(HttpMethod.GET, "/api/a043/init").permitAll()
		    		.requestMatchers(HttpMethod.POST, "/api/a043/login").permitAll()
		    		.requestMatchers(HttpMethod.POST, "/api/secondapi/ediOtsuka.do").permitAll()
		    		.requestMatchers("/error").permitAll()
		    		.anyRequest()
		    		.authenticated())
		    .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
		    .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.sameOrigin()));
		return http.build();
	}
}
