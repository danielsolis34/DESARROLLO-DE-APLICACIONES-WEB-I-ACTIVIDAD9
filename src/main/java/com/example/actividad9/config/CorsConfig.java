package com.example.actividad9.config;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        
        config.setAllowCredentials(true);
        
        config.setAllowedOrigins(Arrays.asList(
                "http://localhost:3000", 
                "http://localhost:4200",  
                "http://localhost:5173", 
                "http://localhost:8081"  
        ));
        
     
        config.setAllowedMethods(Arrays.asList(
                "GET",  
                "POST",   
                "PUT",     
                "PATCH",  
                "DELETE", 
                "OPTIONS"  
        ));
        
       
        config.setAllowedHeaders(Arrays.asList(
                "Content-Type",     
                "Authorization",      
                "X-Requested-With",  
                "Accept",    
                "Origin",       
                "Access-Control-Request-Method",
                "Access-Control-Request-Headers"
        ));
        
        config.setExposedHeaders(Arrays.asList(
                "Access-Control-Allow-Origin",
                "Access-Control-Allow-Credentials",
                "Authorization",
                "Content-Type"
        ));
        
     
        config.setMaxAge(3600L);
        
        
        source.registerCorsConfiguration("/**", config);
        
        return new CorsFilter(source);
    }
    
}