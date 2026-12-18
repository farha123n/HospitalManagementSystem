
package com.hospital.HospitalManagementSystem.config;

import com.hospital.HospitalManagementSystem.Entity.Role;
import com.hospital.HospitalManagementSystem.Security.JwtAuthFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationEntryPointFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
    @EnableWebSecurity
@RequiredArgsConstructor
@Slf4j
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
                    .cors(Customizer.withDefaults())
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(request -> request
                            .requestMatchers(
                                    "/",
                                    "/auth/login",
                                    "/auth/register",
                                    "/about",
                                    "/contact",
                                    "/css/**",
                                    "/uploads/**"

                            ).permitAll()

                            // Public doctor directory
                            .requestMatchers(HttpMethod.GET, "/d/doctor").permitAll()
                            .requestMatchers(HttpMethod.GET, "/d/{id}").permitAll()

                            // Admin creates doctor profiles
                            .requestMatchers(HttpMethod.POST, "/d/admin/d/**")
                            .hasRole("ADMIN")
                            .requestMatchers(HttpMethod.POST, "/appointment/{id}")
                            .hasAnyRole("PATIENT", "ADMIN")
                            // Doctor appointments
                            .requestMatchers(HttpMethod.GET, "/d/appointment")
                            .hasRole("PATIENT")

                            // Doctor management
                            .requestMatchers(HttpMethod.PUT, "/d/**")
                            .hasRole("ADMIN")

                            .requestMatchers(HttpMethod.DELETE, "/d/**")
                            .hasRole("ADMIN")
                            .requestMatchers(HttpMethod.PUT, "/user/**").hasRole("ADMIN")
                            .requestMatchers("/d/admin/**")
                            .hasRole("ADMIN")

                            .requestMatchers("/patient/**")
                            .hasRole("ADMIN")

                            .anyRequest().authenticated()
                    )
                    .sessionManagement(session ->
                            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                    )
                    . addFilterBefore(jwtAuthFilter,
                    UsernamePasswordAuthenticationFilter.class)
                    .exceptionHandling(exceptionConfig ->
                            exceptionConfig.accessDeniedHandler(
                                    (HttpServletRequest request,
                                     HttpServletResponse response,

                                     AccessDeniedException exception) -> {

                                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                                        response.setContentType("application/json");

                                        response.getWriter().write(
                                                "{\"error\":\"Access Denied\",\"message\":\"You don't have permission to access this resource\"}"
                                        );
                                    }
                            )
                    )

            ;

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



