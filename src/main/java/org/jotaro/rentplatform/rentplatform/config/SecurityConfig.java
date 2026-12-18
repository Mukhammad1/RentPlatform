package org.jotaro.rentplatform.rentplatform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration //сообщает Spring что этот класс содержит конфигурацию, которую нужно обработать при запуске приложения.
@EnableWebSecurity //включает поддержку настройки веб безопасности Spring Security.
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
       http.authorizeHttpRequests(auth -> auth
               .requestMatchers(HttpMethod.POST, "/users/register").permitAll() //регистрация пока не работает
               .requestMatchers(HttpMethod.GET, "/properties", "/properties/*").permitAll()
               .requestMatchers(HttpMethod.GET, "/users/me").authenticated()
               .requestMatchers(HttpMethod.POST, "/properties").authenticated()
               .requestMatchers(HttpMethod.PUT, "/properties/*").authenticated()
                   .requestMatchers(HttpMethod.DELETE, "/properties/*").authenticated()
                   .requestMatchers("/rental-requests/**").authenticated()
                   .requestMatchers("/rental-contracts/**").authenticated()
                   .requestMatchers(HttpMethod.PATCH, "//rental-requests/*/status")
                   .hasRole("ADMIN")
                   .requestMatchers(HttpMethod.GET, "/users")
                   .hasRole("ADMIN")
                   .anyRequest().authenticated());

           http.csrf(AbstractHttpConfigurer::disable);
           http.httpBasic(withDefaults());


            return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
        }

    }
