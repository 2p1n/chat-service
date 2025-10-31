package com.giga.demogigachat.controller;

import com.giga.demogigachat.model.ChatMessage;
import com.giga.demogigachat.service.ChatMessageService;
import com.giga.demogigachat.service.ChatRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Controller
public class ChatController {

    @Autowired
    private ChatMessageService chatMessageService;
    @Autowired
    private ChatRoomService chatRoomService;

    @MessageMapping("/chat") // every message that is sent to /chat will be routed to sendMessage method
    @SendTo("/topic/messages") // @SendTo annotation will send the method return to a /topic/messages where the client is subscribed
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage) {
        chatMessage.setTimestamp(LocalDateTime.now().truncatedTo(ChronoUnit.MICROS));
        chatRoomService.updateChatRoomLastMessageDate(chatMessage.getChatroomId(), chatMessage.getTimestamp());

        return chatMessageService.saveChatMessage(chatMessage);
    }
}