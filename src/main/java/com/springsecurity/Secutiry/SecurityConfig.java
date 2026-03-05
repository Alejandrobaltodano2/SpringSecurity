package com.springsecurity.Secutiry;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import javax.sql.DataSource;
import java.util.List;

@Configuration
//@EnableMethodSecurity
public class SecurityConfig {


    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.addFilterBefore(new ApiKeyFilter(),BasicAuthenticationFilter.class);
        var requestHander = new CsrfTokenRequestAttributeHandler();
        requestHander.setCsrfRequestAttributeName("_csrf");
        http.authorizeHttpRequests(auth ->
                        //auth.requestMatchers("/loans", "/balance", "/accounts", "/cards")
                          auth
                                  //.requestMatchers("/loans").hasAuthority("VIEW_LOANS")
                                  //.requestMatchers("/balance").hasAuthority("VIEW_BALANCE")
                                  //.requestMatchers("/cards").hasAuthority("VIEW_CARDS")
                                  //.requestMatchers("/accounts").hasAnyAuthority("VIEW_ACCOUNT","VIEW_CARDS")
                                  .requestMatchers("/loans","/balance").hasRole("USER")
                                  .requestMatchers("/accounts","/cards").hasRole("ADMIN")
                                .anyRequest().permitAll())
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults());
        http.cors(cors -> corsConfigurationSource());
        http.csrf(csrf -> csrf.csrfTokenRequestHandler(requestHander)
                .ignoringRequestMatchers("/welcome","/about_us")
                        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                ).addFilterAfter(new CsrfCookieFilter(), BasicAuthenticationFilter.class);
        return http.build();
    }

    /*
    @Bean
    InMemoryUserDetailsManager inMemoryUserDetailsManager() {

        var admin = User.withUsername("janobaf2").password("12345")
                .authorities("ADMIN").build();

        var user = User.withUsername("janobaf").password("12345")
                .authorities("USER").build();

        return new InMemoryUserDetailsManager(admin, user);
    }

    */


    /*
    @Bean
    UserDetailsService userDetailsService(DataSource dataSource){
        return new JdbcUserDetailsManager(dataSource);
    }
    */

    @Bean
    PasswordEncoder passwordEncoder()
    {
        return NoOpPasswordEncoder.getInstance();
        //return new BCryptPasswordEncoder();
    }

    @Bean
    CorsConfigurationSource corsConfigurationSource ()
    {
        var config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:4200/"));
        config.setAllowedMethods(List.of("POST","GET","PUT","DELETE"));
        config.setAllowedHeaders(List.of("*"));
        var source  = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**",config);
        return  source;
    }

}
