package com.VSCMS.Vehicle.Service.Center.Management.System.SpringConfiguration;

import java.io.IOException;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurity {
	
	
    @Bean
    public SecurityFilterChain securityfilterchain(HttpSecurity https) throws  IOException {
    	https.csrf(csrf -> csrf.disable())
    	.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
    	
        

        return https.build();

    }

}
