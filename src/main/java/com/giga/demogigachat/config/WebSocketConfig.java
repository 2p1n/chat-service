package com.giga.demogigachat.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    /*
        We enable a simple memory-based message broker. In this case, every client must
        subscribe to a topic prefixed with /topic to receive the messages and
        every message sent to server must be prefixed with /app.
    */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {

        config.enableSimpleBroker("/topic");
        // STOMP messages whose destination header begins with /app are routed to
        // @MessageMapping methods in @Controller classes
        config.setApplicationDestinationPrefixes("/app");
        //      config.enableStompBrokerRelay("/topic");
        //      if we are using a dedicated broker instead of the simple in-memory broker,
        //      we use the enableStompBrokerRelay method instead
    }

    //  register the Handshake end point and set all allowed origins (what does this exactly mean?)
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // /ws is the HTTP URL for the endpoint to which a WebSocket (or SockJS) client needs to connect for the WebSocket handshake
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }
}