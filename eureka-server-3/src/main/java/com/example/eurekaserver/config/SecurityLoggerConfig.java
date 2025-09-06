// package com.example.eurekaserver.config;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
// import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
// import org.springframework.security.authorization.event.AuthorizationDeniedEvent;
// import org.springframework.context.event.EventListener;

// @Configuration
// public class SecurityLoggerConfig {

//     private static final Logger logger = LoggerFactory.getLogger(SecurityLoggerConfig.class);

//     @EventListener
//     public void onAuthenticationSuccess(AuthenticationSuccessEvent event) {
//         String username = event.getAuthentication().getName();
//         logger.info("Authentication successful for user: {}", username);
//     }

//     @EventListener
//     public void onAuthenticationFailure(AuthenticationFailureBadCredentialsEvent event) {
//         String username = event.getAuthentication().getName();
//         String remoteAddress = getRemoteAddress();
//         logger.warn("Authentication failed for user: {} from IP: {}", username, remoteAddress);
//     }

//     @EventListener
//     public void onAuthorizationDenied(AuthorizationDeniedEvent event) {
//         String username = event.getAuthentication().getName();
//         String resource = event.getAuthorizationContext().getRequest().getRequestURI();
//         logger.warn("Authorization denied for user: {} accessing resource: {}", username, resource);
//     }

//     private String getRemoteAddress() {
//         // In a real implementation, you would get this from the request context
//         // For demo purposes, we'll return a placeholder
//         return "127.0.0.1";
//     }

//     @Bean
//     public SecurityRequestLogger securityRequestLogger() {
//         return new SecurityRequestLogger();
//     }

//     public static class SecurityRequestLogger {
//         private static final Logger logger = LoggerFactory.getLogger(SecurityRequestLogger.class);

//         public void logRequest(String method, String path, String remoteAddr) {
//             logger.debug("Request received: {} {} from {}", method, path, remoteAddr);
//         }

//         public void logSensitiveRequest(String method, String path, String remoteAddr) {
//             logger.info("Sensitive request: {} {} from {}", method, path, remoteAddr);
//         }
//     }
// }
