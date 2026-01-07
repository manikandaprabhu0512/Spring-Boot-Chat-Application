package com.manikanda.chat_application_apigateway.filter;

import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.manikanda.chat_application_apigateway.service.JWTService;

import reactor.core.publisher.Mono;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;

@Component
public class AuthFilter extends AbstractGatewayFilterFactory<AuthFilter.Config>{

    @Autowired
    private RouteValidator routeValidator;
    @Autowired
    private JWTService jwtService;

    public AuthFilter() {
        super(Config.class);
    }
    
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            
            ServerHttpRequest request = exchange.getRequest();
            System.out.println("SECURED ROUTE: " + routeValidator.isSecured.test(request));
            System.out.println("PATH: " + request.getURI().getPath());

            // 1. Check if the route is secured
            if (routeValidator.isSecured.test(request)) {
                
                // 2. Check for Authorization header
                if (!request.getHeaders().containsHeader(HttpHeaders.AUTHORIZATION)) {
                    return onError(exchange, "Missing Authorization Header", HttpStatus.UNAUTHORIZED);
                }

                String authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                    return onError(exchange, "Invalid Authorization Header", HttpStatus.UNAUTHORIZED);
                }

                String token = authHeader.substring(7);

                try {
                    // 3. Validate Token
                    if (jwtService.validateToken(token)) {
                        String username = jwtService.extractUsername(token);
                        Long userId = jwtService.extractUserId(token);

                        // 4. MUTATE the request to inject headers
                        ServerHttpRequest modifiedRequest = exchange.getRequest().mutate()
                                .header("X-Auth-User", username)
                                .header("X-Auth-ID", String.valueOf(userId))
                                .build();

                        // 5. CONTINUE with the NEW exchange
                        System.out.println("Passing to next Service");
                        return chain.filter(exchange.mutate().request(modifiedRequest).build());
                    } else {
                        return onError(exchange, "Invalid Token", HttpStatus.FORBIDDEN);
                    }
                } catch (Exception e) {
                    return onError(exchange, "Token Validation Failed", HttpStatus.FORBIDDEN);
                }
            }
            // If route is NOT secured, just pass through
            return chain.filter(exchange);
        };
    }

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus httpStatus) {
        exchange.getResponse().setStatusCode(httpStatus);
        return exchange.getResponse().setComplete();
    }

    public static class Config {   
    }
}
