// package com.devsync.security;

// import jakarta.servlet.FilterChain;
// import jakarta.servlet.ServletException;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;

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

//         private final JwtService jwtService;

//         private final CustomUserDetailsService userDetailsService;

//         @Override
//         protected void doFilterInternal(
//                         HttpServletRequest request,
//                         HttpServletResponse response,
//                         FilterChain filterChain)
//                         throws ServletException, IOException {

//                 String path = request.getServletPath();

//                 // 🔥 PUBLIC APIs SKIP
//                 if (path.startsWith("/api/auth")
//                                 || path.startsWith("/api/task")) {

//                         filterChain.doFilter(request, response);

//                         return;
//                 }

//                 String authHeader = request.getHeader("Authorization");

//                 String token = null;

//                 String email = null;

//                 if (authHeader != null
//                                 && authHeader.startsWith("Bearer ")) {

//                         try {

//                                 token = authHeader.substring(7);

//                                 email = jwtService.extractEmail(token);

//                         } catch (Exception e) {

//                                 System.out.println(
//                                                 "Invalid Token: "
//                                                                 + e.getMessage());

//                                 filterChain.doFilter(
//                                                 request,
//                                                 response);

//                                 return;
//                         }
//                 }

//                 if (email != null
//                                 && SecurityContextHolder
//                                                 .getContext()
//                                                 .getAuthentication() == null) {

//                         UserDetails userDetails = userDetailsService
//                                         .loadUserByUsername(email);

//                         if (jwtService.isTokenValid(
//                                         token,
//                                         email)) {

//                                 UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//                                                 userDetails,
//                                                 null,
//                                                 userDetails.getAuthorities());

//                                 authToken.setDetails(
//                                                 new WebAuthenticationDetailsSource()
//                                                                 .buildDetails(request));

//                                 SecurityContextHolder
//                                                 .getContext()
//                                                 .setAuthentication(authToken);
//                         }
//                 }

//                 filterChain.doFilter(request, response);
//         }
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

                String path = request.getServletPath();

                // ✅ PUBLIC APIs SKIP (FIXED)
                if (path.startsWith("/api/auth")
                                || path.startsWith("/api/task")
                                || path.startsWith("/api/kanban")) {

                        filterChain.doFilter(request, response);
                        return;
                }

                String authHeader = request.getHeader("Authorization");
                String token = null;
                String email = null;

                // ✅ SAFE TOKEN EXTRACTION
                if (authHeader != null && authHeader.startsWith("Bearer ")) {

                        try {
                                token = authHeader.substring(7);
                                email = jwtService.extractEmail(token);

                        } catch (Exception e) {
                                System.out.println("JWT Error: " + e.getMessage());
                                filterChain.doFilter(request, response);
                                return;
                        }
                }

                // ✅ AUTH SET ONLY IF VALID
                if (email != null &&
                                SecurityContextHolder.getContext().getAuthentication() == null) {

                        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

                        if (jwtService.isTokenValid(token, email)) {

                                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                                                userDetails,
                                                null,
                                                userDetails.getAuthorities());

                                authToken.setDetails(
                                                new WebAuthenticationDetailsSource().buildDetails(request));

                                SecurityContextHolder.getContext().setAuthentication(authToken);
                        }
                }

                filterChain.doFilter(request, response);
        }
}