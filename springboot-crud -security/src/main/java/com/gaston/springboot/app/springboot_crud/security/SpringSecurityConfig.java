package com.gaston.springboot.app.springboot_crud.security;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import com.gaston.springboot.app.springboot_crud.security.filter.JwtAuthenticationFilter;
import com.gaston.springboot.app.springboot_crud.security.filter.JwtValidationFilter;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SpringSecurityConfig { 


    @Autowired
    private AuthenticationConfiguration authenticationConfiguration;
    // The AuthenticationConfiguration class is used to configure authentication settings

    @Bean
    AuthenticationManager authenticationManager() throws Exception {
        // The authenticationManager method is annotated with @Bean, which means it will be managed by the Spring container
        // The authenticationManager method returns an AuthenticationManager object, which is used to manage authentication
        return authenticationConfiguration.getAuthenticationManager();
    }
    
    // This method is used to encode passwords
    // It uses the BCryptPasswordEncoder class to hash passwords
    // The BCryptPasswordEncoder class is a part of the Spring Security framework
    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    // This method is used to configure the security filter chain
    // It uses the HttpSecurity class to configure security settings
    // The HttpSecurity class is a part of the Spring Security framework
    // The filterChain method is annotated with @Bean, which means it will be managed by the Spring container
    // The filterChain method returns a SecurityFilterChain object, which is used to configure security settings
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests((authz) -> authz
        .requestMatchers(HttpMethod.GET,"/api/users").permitAll()
        .requestMatchers(HttpMethod.POST,"/api/users/register").permitAll()
        // .requestMatchers(HttpMethod.POST,"/api/users").hasRole("ADMIN") // Only users with the ADMIN role can register new users
        // .requestMatchers(HttpMethod.GET,"/api/products", "/api/products/{id}").hasAnyRole("ADMIN", "USER") 
        // .requestMatchers(HttpMethod.POST,"/api/products").hasRole("ADMIN")
        // .requestMatchers(HttpMethod.PUT,"/api/products/{id}").hasRole("ADMIN")
        // .requestMatchers(HttpMethod.DELETE,"/api/products/{id}").hasRole("ADMIN")
        .anyRequest().authenticated())
        .addFilter(new JwtAuthenticationFilter(authenticationManager()))// This line adds the JwtAuthenticationFilter to the security filter chain
        .addFilter(new JwtValidationFilter(authenticationManager()))
        .csrf(config -> config.disable())
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .build();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(Arrays.asList("*")); // Allows all origins
        config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE")); // Allows all HTTP methods
        config.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type")); // Allows specific headers}
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); // Applies the CORS configuration to all endpoints
        return source;
    }

    @Bean
    FilterRegistrationBean<CorsFilter> corsFilter(){
        FilterRegistrationBean<CorsFilter> registrationBean = new FilterRegistrationBean<>(
                new CorsFilter(corsConfigurationSource()));
        registrationBean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return registrationBean;
    }
}