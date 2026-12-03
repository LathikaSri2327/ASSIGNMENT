package com.example.urlshortener.security;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import io.jsonwebtoken.JwtException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
 private final JwtService jwtService; private final UserDetailsService userDetailsService;
 public JwtAuthenticationFilter(JwtService jwtService,UserDetailsService userDetailsService){
  this.jwtService=jwtService; this.userDetailsService=userDetailsService;
 }
 @Override protected void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain chain)
  throws ServletException,IOException {
  String header=request.getHeader("Authorization");
  if(header==null || !header.startsWith("Bearer ")){chain.doFilter(request,response);return;}
  String token=header.substring(7);
  try{
   String username=jwtService.extractUsername(token);
   if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
    UserDetails user=userDetailsService.loadUserByUsername(username);
    if(jwtService.isTokenValid(token,username)){
     var auth=new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
     auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
     SecurityContextHolder.getContext().setAuthentication(auth);
    }
   }
  }catch(JwtException | IllegalArgumentException ex){
   SecurityContextHolder.clearContext(); response.setStatus(401);
   response.setContentType("application/json");
   response.getWriter().write("{\"error\":\"Invalid or expired JWT token\"}"); return;
  }
  chain.doFilter(request,response);
 }
}
