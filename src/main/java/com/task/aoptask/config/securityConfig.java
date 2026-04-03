package com.task.aoptask.config;

import com.task.aoptask.service.UserService;
import org.aspectj.lang.annotation.Around;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.AbstractSecurityBuilder;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;

//@Configuration
//public class securityConfig {
//
//
//    @Bean
//    public InMemoryUserDetailsManager inMemoryUserDetailsManager() {
//        UserDetails michael = User.builder()
//                .username("michael")
//                .password("{noop}12345")
//                .roles("CUSTOMER")
//                .build();
//
//
//        UserDetails mukesh = User.builder()
//                .username("mukesh")
//                .password("{noop}12345")
//                .roles("ADMIN")
//                .build();
//
//
//        UserDetails sagar = User.builder()
//                .username("sagar")
//                .password("{noop}12345")
//                .roles("ADMINISTRATOR")
//                .build();
//
//        return new InMemoryUserDetailsManager(michael, mukesh,sagar);
//    }
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.authorizeHttpRequests(configurer ->
//                configurer
//                        .requestMatchers(HttpMethod.GET, "/emp/**").hasAnyRole("USER", "ADMIN")
//                        .requestMatchers(HttpMethod.POST, "/emp/**").hasRole("ADMIN")
//                        .requestMatchers(HttpMethod.PUT, "/emp/**").hasRole("ADMIN")
//                        .requestMatchers(HttpMethod.DELETE, "/emp/**").hasRole("ADMIN")
//                        .requestMatchers(HttpMethod.PATCH, "/emp/**").hasRole("ADMIN")
//                        .requestMatchers("/register/**").permitAll()
//        );
//
//        http.httpBasic(Customizer.withDefaults());
//
//        http.csrf(csrf -> csrf.disable());
//
//        return http.build();
//    }
//
//}
