package com.fresco.tenderManagement.security;



import com.fresco.tenderManagement.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
@EnableWebSecurity
public class SecurityConfiguration  {

@Autowired
    private LoginService loginService;

@Autowired
    private AuthenticationFilter authFilter;
@Bean
  public SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception{
      return http.csrf(csrf->csrf.disable())
              .authorizeHttpRequests(auth->auth
                      .requestMatchers("/login").permitAll()
                      .requestMatchers("/bidding/list").hasAnyAuthority("BIDDER","APPROVER")
                      .requestMatchers("/bidding/update/**").hasAuthority("APPROVER")
                      .requestMatchers("/bidding/add").hasAuthority("BIDDER")
                      .requestMatchers("/bidding/delete/**").hasAnyAuthority("BIDDER","APPROVER")
                      .anyRequest().authenticated())
              .exceptionHandling(ex->ex.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
              .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
              .addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class)
              .build();


  }


    // must use this because passwords in DB are NOT BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
@Bean
    AuthenticationManager authenticationManager (AuthenticationConfiguration config) throws Exception {
    return config.getAuthenticationManager();
}
}
