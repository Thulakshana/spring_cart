package com.example.cart.config;

import com.example.cart.security.token_validation_filter;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@AllArgsConstructor
public class security_configuration {

    private final token_validation_filter validate_filters;

    @Bean
    public PasswordEncoder password_encoder(){
        return new BCryptPasswordEncoder();
    }

   // @Bean
  //  public SecurityFilterChain sc_filter_chain(HttpSecurity http)throws Exception{
   //     http.cors(cors->{}).csrf(csrf->csrf.disable())
    //            .authorizeHttpRequests(auth->auth.requestMatchers(
    //                    "/register/register",
    //                    "/register/loging"
    //            ).permitAll().requestMatchers("/product/**").hasRole("admin").anyRequest().authenticated()).addFilterBefore(validate_filters, UsernamePasswordAuthenticationFilter.class);
//
    //    return http.build();
  //  }



    @Bean
    public SecurityFilterChain sc_filter_chain(
            HttpSecurity http) throws Exception {

        http.cors(cors -> {})
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/register/register",
                                "/register/loging",
                                "/product/all",
                                "/uploads/**"
                        ).permitAll()

                        .requestMatchers("/product/**")
                        .hasRole("admin")

                        .requestMatchers("/cart/**")
                        .hasRole("user")

                        .anyRequest().authenticated()
                )

                .addFilterBefore(
                        validate_filters,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }


}
