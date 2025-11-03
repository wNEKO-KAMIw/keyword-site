package com.example.keywordApp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails admin = User.withDefaultPasswordEncoder()
                                .username("admin")
                                .password("admin123")
                                .roles("ADMIN")
                                .build();

        UserDetails user = User.withDefaultPasswordEncoder()
                               .username("user")
                               .password("user123")
                               .roles("USER")
                               .build();

        return new InMemoryUserDetailsManager(admin, user);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // H2コンソールは全員アクセス可
                .requestMatchers("/h2-console/**").permitAll()
                // /keywords/** は ADMIN のみアクセス可
                .requestMatchers("/keywords/**").hasAnyRole("ADMIN","USER")
                // その他のページは全員アクセス可
                .anyRequest().permitAll()
            )
            // H2コンソールはCSRF無効化
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
            )
            // H2コンソールを iframe 内で表示可能に
            .headers(headers -> headers
                .frameOptions().sameOrigin()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            .logout(logout -> logout.permitAll());

        return http.build();
    }

}
