//package com.example.tryapp2.Auth;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import java.io.IOException;
//import java.util.List;
//
//@Component
//public class JwtAuthFilter extends OncePerRequestFilter {
//
//    @Value("${supabase.jwt.secret}")
//    private String secret;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    FilterChain filterChain)
//            throws ServletException, IOException {
//
//
//        String authHeader=request.getHeader("Authorization");
//        if (authHeader !=null && authHeader.startsWith("Bearer ")) {
//
//            String token=authHeader.substring(7);
//
//        try {
//            Claims claims=Jwts.parserBuilder()
//                    .setSigningKey(secret.getBytes())
//                    .build()
//                    .parseClaimsJws(token)
//                    .getBody();
//            String email =claims.get("email", String.class);
//
//            UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(email,null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
//            SecurityContextHolder.getContext().setAuthentication(authentication);
//
//
//        }
//catch (Exception e ){
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            return;}
//    }
//
//    filterChain.doFilter(request,response);
//    }
//}
