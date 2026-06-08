package com.example.OAthu.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfiguration {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        //user can enter without authorization due to premit all
        http.authorizeHttpRequests(requests->requests
                .requestMatchers("/public").permitAll()
                .anyRequest().authenticated()
        );
        //only user with authentication is allowed
        //http.authorizeHttpRequests(request->request.anyRequest().permitAll());
        http.oauth2Login(Customizer.withDefaults());
        return http.build();
    }
}
