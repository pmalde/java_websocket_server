package com.example.websocketserver;

import com.example.websocketserver.security.JwtUtil;
import com.example.websocketserver.security.WebSocketAuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import org.springframework.web.socket.handler.BinaryWebSocketHandler;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    @Autowired
    private WebSocketHandler webSocketHandler;

    @Autowired
    private BinaryWebSocketHandler binaryWebSocketHandler;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(webSocketHandler, "/ws")
                .addInterceptors(new WebSocketAuthInterceptor(jwtUtil))
                .setAllowedOrigins("*");
                
        registry.addHandler(binaryWebSocketHandler, "/ws/proto")
                .addInterceptors(new WebSocketAuthInterceptor(jwtUtil))
                .setAllowedOrigins("*");
    }
}
