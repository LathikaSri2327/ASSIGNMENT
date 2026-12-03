package com.example.urlshortener.security;
import com.example.urlshortener.repository.UserRepository;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
@Configuration
public class SecurityConfig {
 private final JwtAuthenticationFilter jwtFilter;
 public SecurityConfig(JwtAuthenticationFilter jwtFilter){this.jwtFilter=jwtFilter;}
 @Bean UserDetailsService userDetailsService(UserRepository repo){
  return username -> repo.findByUsername(username)
   .map(u -> org.springframework.security.core.userdetails.User.withUsername(u.getUsername())
    .password(u.getPassword()).roles("USER").build())
   .orElseThrow(() -> new UsernameNotFoundException("User not found"));
 }
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean AuthenticationProvider authenticationProvider(UserDetailsService uds,PasswordEncoder encoder){
  DaoAuthenticationProvider p=new DaoAuthenticationProvider(uds); p.setPasswordEncoder(encoder); return p;
 }
 @Bean AuthenticationManager authenticationManager(AuthenticationConfiguration c)throws Exception{return c.getAuthenticationManager();}
 @Bean SecurityFilterChain securityFilterChain(HttpSecurity http,AuthenticationProvider provider)throws Exception{
  http.csrf(c->c.disable()).formLogin(f->f.disable()).httpBasic(b->b.disable())
   .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .authorizeHttpRequests(a->a.requestMatchers("/api/auth/**","/error").permitAll()
    .requestMatchers(HttpMethod.GET,"/{shortCode}").permitAll().anyRequest().authenticated())
   .authenticationProvider(provider)
   .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);
  return http.build();
 }
}
