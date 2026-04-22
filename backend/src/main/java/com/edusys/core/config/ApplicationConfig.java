package com.edusys.core.config;

import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class ApplicationConfig {

    private final UserRepository userRepository;
    private final com.edusys.security.service.UserIdentifierResolver identifierResolver;

    @Bean
    public UserDetailsService userDetailsService() {
        return identifier -> identifierResolver.resolveUser(identifier)
                .map(user -> {
                    java.util.Set<org.springframework.security.core.GrantedAuthority> authorities = new java.util.HashSet<>();
                    
                    // Add Roles
                    user.getRoles().forEach(role -> {
                        authorities.add(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + role.getCode()));
                        
                        // Add Permissions within Roles
                        if (role.getPermissions() != null) {
                            role.getPermissions().forEach(permission -> {
                                authorities.add(new org.springframework.security.core.authority.SimpleGrantedAuthority(permission.getCode()));
                            });
                        }
                    });
                    
                    return org.springframework.security.core.userdetails.User.builder()
                        .username(user.getUsername())
                        .password(user.getPassword())
                        .authorities(authorities)
                        .build();
                })
                .orElseThrow(() -> new UsernameNotFoundException("User not found with identifier: " + identifier));
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
