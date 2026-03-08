package com.example.SpringSecurity.controller;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfigSample {

    //to disable csrf to run post req.
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
               // .formLogin(Customizer.withDefaults()) //to get login form in browser
                //.httpBasic(a -> {})  //to login from insomnia
                .httpBasic(Customizer.withDefaults()) // same as above line
                .sessionManagement(s ->
                        s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // to make the session stateless


        return http.build();
    }

    //this is just to create user manually n add
    @Bean
    public UserDetailsService users() {
        UserDetails user = User
                .withUsername("sajid")
                .password("{noop}ora1234")
                //.password(passwordEncoder().encode("ora1234"))
                .roles("USER")
                .build();
        UserDetails user2 = User
                .withUsername("sss")
                .password("{noop}ora123")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user,user2);
    }

    //@Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
