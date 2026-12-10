package com.hospital.HospitalManagementSystem.Security;

import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.Entity.UserPrincipal;
import com.hospital.HospitalManagementSystem.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
@Slf4j
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    private final UserRepository userRepository;
    private final AuthUtil authUtil;
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();

        return path.equals("/auth/register")
                || path.equals("/auth/login");
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
         log.info("income request {}", request.getRequestURI());
        System.out.println("REQUEST: " + request.getRequestURI());
        System.out.println("AUTH HEADER: " +
                request.getHeader("Authorization"));
         final String requestTokenHeader= request.getHeader("Authorization");
        if (requestTokenHeader == null ||
                !requestTokenHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        String token = requestTokenHeader.substring(7).trim();;
         String username=authUtil.getUserNameFromToken(token);
        if(username != null &&
                SecurityContextHolder.getContext().getAuthentication() == null)
        {
            UserEntity user = userRepository.findByUsername(username).orElseThrow();

            UserPrincipal principal = new UserPrincipal(user);
            System.out.println("Username: " + principal.getUsername());
            System.out.println("Authorities: " + principal.getAuthorities());
            System.out.println("Authenticated username: " + principal.getUsername());
            System.out.println("Authenticated user ID: " + user.getId());
            System.out.println("Database roles: " + user.getRoles());
            System.out.println("Authorities: " + principal.getAuthorities());
            UsernamePasswordAuthenticationToken token1 =
                    new UsernamePasswordAuthenticationToken(
                            principal, null, principal.getAuthorities()
                    );

            SecurityContextHolder.getContext().setAuthentication(token1);
        }
        System.out.println("REQUEST URI: " + request.getRequestURI());
        System.out.println("REQUEST METHOD: " + request.getMethod());
        var currentAuth =
                SecurityContextHolder.getContext().getAuthentication();

        System.out.println("Principal: " + currentAuth.getPrincipal());
        System.out.println("Authenticated: " + currentAuth.isAuthenticated());
        System.out.println("Authorities: " + currentAuth.getAuthorities());
        var auth = SecurityContextHolder.getContext()
                .getAuthentication();

        System.out.println("========== SECURITY DEBUG ==========");
        System.out.println("URI: " + request.getRequestURI());
        System.out.println("Method: " + request.getMethod());
        System.out.println("Authenticated: " + auth.isAuthenticated());
        System.out.println("Authorities: " + auth.getAuthorities());
        System.out.println("Principal: " + auth.getPrincipal());
        System.out.println("====================================");
        filterChain.doFilter(request, response);
    }

}
