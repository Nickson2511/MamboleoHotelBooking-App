package com.nickson2511.mamboleohotel.security;

// Importing necessary Spring classes for configuration and CORS (Cross-Origin Resource Sharing)
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration  // Marks this class as a Spring configuration class (like a settings file)
public class CorsConfig {

    // --------------------------------------------------------------
    //  BEAN: webMvcConfigurer()
    // --------------------------------------------------------------
    // This method defines and returns a WebMvcConfigurer bean.
    // A "bean" is just an object managed by Spring’s IoC container — it’s reusable anywhere.
    @Bean
    public WebMvcConfigurer webMvcConfigurer() {

        // Return a new anonymous implementation of WebMvcConfigurer interface
        return new WebMvcConfigurer() {

            // --------------------------------------------------------------
            //  METHOD: addCorsMappings()
            // --------------------------------------------------------------
            // This method configures CORS (Cross-Origin Resource Sharing)
            // to control which frontend origins can access your backend APIs.
            @Override
            public void addCorsMappings(CorsRegistry registry) {

                registry.addMapping("/**") // Allow all endpoints in your backend (/** means any path)
                        .allowedMethods("GET", "POST", "PUT", "DELETE") // Allow only these HTTP methods
                        .allowedOrigins("*"); // Allow all domains (e.g., http://localhost:3000)
                //  In production, you should replace "*" with specific domains for security,
                // e.g., .allowedOrigins("https://greenleafapp.com")
            }
        };
    }
}
