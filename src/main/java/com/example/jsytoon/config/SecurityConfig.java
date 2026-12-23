package com.example.jsytoon.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/comment/registration/**", "/comment/delete/**", "/comment/like/**").authenticated()
                        .requestMatchers("/**", "/login/**", "/signUp/**", "/webtoon/**", "/episode/**", "/upload/**", "/*.css", "/*.js").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(login -> login
                        .loginPage("/login")
                        .loginProcessingUrl("/login/")
                        .defaultSuccessUrl("/", true)
                        .failureHandler((request, response, exception) -> {
                            System.out.println("로그인 실패 원인: " + exception.getMessage());
                            response.sendRedirect("/login/?error");
                        })
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout/")
                        .logoutSuccessUrl("/")
                );

        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
