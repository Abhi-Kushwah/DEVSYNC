
// package com.devsync.security;

// import jakarta.servlet.*;
// import jakarta.servlet.http.*;
// import lombok.RequiredArgsConstructor;
// import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
// import org.springframework.stereotype.Component;
// import org.springframework.web.filter.OncePerRequestFilter;

// import java.io.IOException;

// @Component
// @RequiredArgsConstructor
// public class JwtAuthFilter extends OncePerRequestFilter {

//     private final JwtService jwtService;
//     private final CustomUserDetailsService userDetailsService;

//     @Override
//     protected void doFilterInternal(
//             HttpServletRequest request,
//             HttpServletResponse response,
//             FilterChain filterChain) throws ServletException, IOException {

//         String authHeader = request.getHeader("Authorization");

//         String token = null;
//         String email = null;

//         if (authHeader != null && authHeader.startsWith("Bearer ")) {

//             try {
//                 token = authHeader.substring(7);
//                 email = jwtService.extractEmail(token);

//             } catch (Exception e) {
//                 System.out.println("❌ Invalid Token: " + e.getMessage());
//                 filterChain.doFilter(request, response);
//                 return;
//             }
//         }

//         if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

//             UserDetails userDetails = userDetailsService.loadUserByUsername(email);

//             if (jwtService.isTokenValid(token, email)) {

//                 UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//                         userDetails,
//                         null,
//                         userDetails.getAuthorities());

//                 authToken.setDetails(
//                         new WebAuthenticationDetailsSource().buildDetails(request));

//                 SecurityContextHolder.getContext().setAuthentication(authToken);
//             }
//         }

//         filterChain.doFilter(request, response);
//     }
// }

package com.devsync.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        // 🔥 Skip Auth APIs
        String path = request.getServletPath();

        if (path.startsWith("/api/auth")) {

            filterChain.doFilter(request, response);

            return;
        }

        // 🔥 Get Authorization Header
        String authHeader = request.getHeader("Authorization");

        String token = null;
        String email = null;

        // 🔥 Extract Token
        if (authHeader != null &&
                authHeader.startsWith("Bearer ")) {

            try {

                token = authHeader.substring(7);

                email = jwtService.extractEmail(token);

            } catch (Exception e) {

                System.out.println(
                        "❌ Invalid Token: "
                                + e.getMessage());

                filterChain.doFilter(
                        request,
                        response);

                return;
            }
        }

        // 🔥 Authenticate User
        if (email != null &&
                SecurityContextHolder
                        .getContext()
                        .getAuthentication() == null) {

            UserDetails userDetails = userDetailsService
                    .loadUserByUsername(email);

            if (jwtService.isTokenValid(token, email)) {

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities());

                authToken.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request));

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
}