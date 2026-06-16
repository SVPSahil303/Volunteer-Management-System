package com.sahil.volunteer_management_system.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.authentication.AuthenticationProvider;

import com.sahil.volunteer_management_system.entity.User;
import com.sahil.volunteer_management_system.repository.UserRepository;
import com.sahil.volunteer_management_system.service.CustomUserDetailsService;



@Configuration
public class SecurityConfig {
        
        private final CustomUserDetailsService customUserDetailsService;

        public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
                this.customUserDetailsService = customUserDetailsService;
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }


        @Bean
        CommandLineRunner createAdmin(UserRepository repository,PasswordEncoder encoder) {
                return args -> {

                        if(repository.findByUsername("admin")
                                .isEmpty()) {

                        User admin = new User();

                        admin.setUsername("admin");

                        admin.setPassword(
                                encoder.encode("admin123"));

                        admin.setRole("ADMIN");

                        repository.save(admin);
                        }

                        if(repository.findByUsername("user")
                                .isEmpty()) {

                        User normalUser = new User();

                        normalUser.setUsername("user");

                        normalUser.setPassword(
                                encoder.encode("user123"));

                        normalUser.setRole("USER");

                        repository.save(normalUser);
                        }
                };
        }

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                        .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/login","/api/**")
                                .permitAll()
                                .requestMatchers("/events/**")
                                .hasRole("ADMIN")
                                .requestMatchers("/volunteers/**")
                                .hasAnyRole("ADMIN","USER")
                                .requestMatchers("/")
                                .authenticated()
                                .anyRequest()
                                .authenticated()
                        )
                        .formLogin(form -> form
                                .loginPage("/login")
                                .defaultSuccessUrl("/", true)
                                .failureUrl("/login?error")
                                .permitAll()
                        )
                        .logout(logout -> logout
                                .logoutSuccessUrl("/login?logout")
                                .permitAll()
                        );

                return http.build();
        }

        
}