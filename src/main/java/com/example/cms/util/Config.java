package com.example.cms.util;

import com.example.cms.dto.transaction.TransactionResponseDTO;
import com.example.cms.model.Transaction;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class Config {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.typeMap(Transaction.class, TransactionResponseDTO.class).addMappings(mapper ->
                mapper.map(src -> src.getCard().getId(), TransactionResponseDTO::setCardId)
        );

        return modelMapper;
    }

// Security Beans

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
                User.builder()
                    .username("khalil")
                    .password(passwordEncoder().encode("test123")) // Or better yet, paste a salted hash here, fetch from a database, or environment variable.
                    .roles("admin", "user")
                    .build(),
                User.builder()
                    .username("john doe")
                    .password(passwordEncoder().encode("wow"))
                    .roles("user")
                    .build()
        );
    }

}