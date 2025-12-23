package com.example.demoSecurity.config;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class StudentConfiguration {
    @Bean

    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        return http.csrf(customize -> customize.disable()).
                authorizeHttpRequests(request ->request.anyRequest().authenticated() )
//        http.formLogin(Customizer.withDefaults());
                .httpBasic(Customizer.withDefaults())
                .sessionManagement( session ->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS) )
                .build();
    }
}