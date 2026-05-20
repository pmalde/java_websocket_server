package com.example.websocketserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.BinaryMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.BinaryWebSocketHandler;

import com.example.websocketserver.proto.MessageProto.ClientMessage;
import com.example.websocketserver.proto.MessageProto.ServerMessage;

@Component
public class ProtobufWebSocketHandler extends BinaryWebSocketHandler {
    
    private static final Logger logger = LoggerFactory.getLogger(ProtobufWebSocketHandler.class);
    
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String username = getUsernameFromSession(session);
        logger.info("Protobuf WebSocket connection established: {} by user: {}", session.getId(), username);
        
        ServerMessage welcomeMessage = ServerMessage.newBuilder()
                .setUsername(username)
                .setContent(String.format("Welcome %s! Connection established.", username))
                .build();

        session.sendMessage(new BinaryMessage(welcomeMessage.toByteArray()));
    }

    @Override
    protected void handleBinaryMessage(WebSocketSession session, BinaryMessage message) throws Exception {
        String username = getUsernameFromSession(session);
        logger.info("Received binary message from user: {} in session: {}", username, session.getId());
        
        //Deserialize the Protobuf message
        ClientMessage receivedMessage = ClientMessage.parseFrom(message.getPayload().array());
        logger.info("Parsed Protobuf message from user: {} - content: {} - session: {}", username, receivedMessage.getContent(), session.getId());
        
        // Process the message and prepare a response
        ServerMessage responseMessage = ServerMessage.newBuilder()
                .setUsername(username)
                .setContent(String.format("Received your message: %s", receivedMessage.getContent()))
                .build();

        session.sendMessage(new BinaryMessage(responseMessage.toByteArray()));
    }

    private String getUsernameFromSession(WebSocketSession session) {
        return (String) session.getAttributes().get("username");
    }
}
