package com.example.volunteer.config;


import com.example.volunteer.service.MyUserDetailsService;
import lombok.AllArgsConstructor;
import org.springframework.beans.propertyeditors.CustomNumberEditor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.authorization.method.AuthorizationProxy;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.security.Security;
@Configuration
@EnableWebSecurity
@AllArgsConstructor
public class SecurityConfig {

    private JWTFilter jwtFilter;

     @Bean
     public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationProvider authenticationProvider) throws Exception {
     return http
           .csrf(customizer -> customizer.disable())

           .authorizeHttpRequests(request -> request.requestMatchers("/api/user/signup","/api/user/login","/swagger-ui/**").permitAll()
                   .anyRequest().authenticated())
           .httpBasic(Customizer.withDefaults())
           .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
           .authenticationProvider(authenticationProvider)
             .addFilterBefore(jwtFilter , UsernamePasswordAuthenticationFilter.class)
             .build();


       }


       @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService){

           DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
           provider.setPasswordEncoder(new BCryptPasswordEncoder(10));
           return provider;

       }

       @Bean
      public AuthenticationManager authenticationManager(AuthenticationConfiguration config){
         return   config.getAuthenticationManager();
       }


}



