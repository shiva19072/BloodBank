package com.demo.bloodbankmanagement.SecureLogin;

import java.util.Set;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
@EnableWebSecurity
public class MultiSecurityConfig {
	
	 @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
	 
	
	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	            	.dispatcherTypeMatchers(jakarta.servlet.DispatcherType.FORWARD, jakarta.servlet.DispatcherType.ERROR).permitAll() 
	                // Publicly accessible pages
	                .requestMatchers("/", "/index", "/loginpage", "/register", "/adminregister","/api/bloodbank/**","/genusers/**").permitAll()
	                .requestMatchers("/css/**", "/js/**", "/images/**", "/static/**", "/favicon.ico").permitAll()
	                // Role-based folder protection
	                .requestMatchers("/mainadmin/**").hasRole("MAINADMIN")
	                .requestMatchers("/hospitaladmin/**").hasRole("HOSPITALADMIN")
	                .requestMatchers("/bankadmin/**").hasRole("BANKADMIN")
	                .requestMatchers("/inventoryadmin/**").hasRole("INVENTORYADMIN")
	                .requestMatchers("/testadmin/**").hasRole("TESTADMIN")
	                .requestMatchers("/genusers/**").hasRole("GENERAL")
	                // Any other request needs authentication
	                .anyRequest().authenticated()
	            )
	            .formLogin(form -> form
	                .loginPage("/loginpage")
	                .loginProcessingUrl("/loginpage") // All roles POST their credentials here
	                .successHandler(customSuccessHandler()) // Directs them to the right dashboard
	                .permitAll()
	            )
	            .logout(logout -> logout
	                .logoutUrl("/logout")
	                .logoutSuccessUrl("/loginpage?logout")
	                .invalidateHttpSession(true)
	                .deleteCookies("JSESSIONID")
	                .permitAll());

	        return http.build();
	    }

	    // This handles redirecting the user to the correct dashboard after login
	    @Bean
	    public AuthenticationSuccessHandler customSuccessHandler() {
	        return (request, response, authentication) -> {
	            Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

	            if (roles.contains("ROLE_MAINADMIN")) {
	                response.sendRedirect("/mainadmin/dashboard");
	            } else if (roles.contains("ROLE_HOSPITALADMIN")) {
	                response.sendRedirect("/hospitaladmin/dashboard");
	            } else if (roles.contains("ROLE_BANKADMIN")) {
	                response.sendRedirect("/bankadmin/dashboard");
	            } else if (roles.contains("ROLE_INVENTORYADMIN")) {
	                response.sendRedirect("/inventoryadmin/dashboard");
	            } else if (roles.contains("ROLE_TESTADMIN")) {
	                response.sendRedirect("/testadmin/dashboard");
	            }
	              else if (roles.contains("ROLE_GENERAL")) { 
	                    response.sendRedirect("/genusers/genuserdashboard"); 
	                } else {
	                    response.sendRedirect("/index"); // Fallback
	                }

	        };
	    }

}
