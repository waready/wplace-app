package com.example.wplace_springboot.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

  @Override
  public void configureMessageBroker(MessageBrokerRegistry config) {
    // broker simple para destinos /topic
    config.enableSimpleBroker("/topic");
    // prefijo para enviar desde el cliente (si tuvieras @MessageMapping); aquí no lo usamos
    config.setApplicationDestinationPrefixes("/app");
  }

  @Override
  public void registerStompEndpoints(StompEndpointRegistry registry) {
    // endpoint SockJS que tu front usa como '/ws'
    registry.addEndpoint("/ws").setAllowedOriginPatterns("*").withSockJS();
  }
}
