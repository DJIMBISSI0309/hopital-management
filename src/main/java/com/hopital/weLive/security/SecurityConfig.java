package com.hopital.weLive.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
   @Autowired
   private PasswordEncoder passwordEncoder;

   @Bean
   public InMemoryUserDetailsManager inMemoryUserDetailsManager(){
    return new InMemoryUserDetailsManager(
       User.withUsername("user1").password(passwordEncoder.encode("12345")).roles("USER").build(),
       User.withUsername("user2").password(passwordEncoder.encode("12345")).roles("DOCTOR").build(),
       User.withUsername("admin").password(passwordEncoder.encode("admin")).roles("USER","DOCTOR","ADMIN").build()
       );

   }
   @Bean
   SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{

     httpSecurity.formLogin(login -> login.loginPage("/login").permitAll())
    .authorizeHttpRequests(auth -> auth
    .requestMatchers("/user/**").hasRole("USER")
    .requestMatchers("/doctor/**").hasRole("DOCTOR")
    .requestMatchers("/admin/**").hasRole("ADMIN")

   .anyRequest().authenticated()
    );
    return httpSecurity.build();
   }
   
}
