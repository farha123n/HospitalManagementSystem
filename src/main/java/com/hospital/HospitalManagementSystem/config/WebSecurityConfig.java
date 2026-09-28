
package com.hospital.HospitalManagementSystem.config;

import com.hospital.HospitalManagementSystem.Security.JwtAuthFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
    @EnableWebSecurity
@RequiredArgsConstructor
    public class WebSecurityConfig {
        @Bean
        public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }
    private final JwtAuthFilter jwtAuthFilter;
        @Autowired
        UserDetailsService userDetailsService;
        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(request -> request
                            .requestMatchers(
                                    "/",
                                    "/auth/login",
                                    "/auth/register",
                                    "/about",
                                    "/contact",
                                    "/css/**",
                                    "/js/**"
                            ).permitAll()
                            .requestMatchers("/admin/**").hasRole("ADMIN")
                            .requestMatchers("/doctor/**").hasRole("DOCTOR")
                            .requestMatchers("/receptionist/**").hasRole("RECEPTIONIST")
                            .requestMatchers("/patient/**").hasRole("PATIENT")
                            .anyRequest().authenticated()

                    )
                    .sessionManagement(session ->
                            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                    )
                    . addFilterBefore(jwtAuthFilter,
                    UsernamePasswordAuthenticationFilter.class);

            return http.build();
        }
        //    @Bean
//    public UserDetailsService userDetailsService(){
//        UserDetails user1=
//        return new InMemoryUserDetailsManager();
//    }
        @Bean
        public AuthenticationProvider authenticationProvider(){
            DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
            provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
            provider.setUserDetailsService(userDetailsService);
            return provider;
        }
        @Bean
        public AuthenticationManager authenticationManager(
                AuthenticationConfiguration configuration) throws Exception {
            return configuration.getAuthenticationManager();
        }
    }



