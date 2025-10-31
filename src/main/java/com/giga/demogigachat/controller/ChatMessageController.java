package com.giga.demogigachat.controller;

import com.giga.demogigachat.model.ChatMessage;
import com.giga.demogigachat.model.ChatRoom;
import com.giga.demogigachat.service.ChatMessageService;
import com.giga.demogigachat.service.ChatRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/chatmessage")
@RequiredArgsConstructor
public class ChatMessageController {

    @Autowired
    ChatMessageService chatMessageService;

    @GetMapping("/getNextXLatestMessagesInChatBeforeTimestamp/{timestamp}/{chatroomId}")
    public List<ChatMessage> getNextXLatestMessagesInChatBeforeTimestamp(@PathVariable("timestamp") String timestamp, @PathVariable("chatroomId") String chatroomId){
        try{
            LocalDateTime dateTime = LocalDateTime.parse(timestamp, DateTimeFormatter.ofPattern(ChatRoomService.DATABASE_DATEFORMAT_STRING) );
            List<ChatMessage> chatMessages = chatMessageService.getNextXLatestMessagesInChatBeforeTimestamp(dateTime, 10, chatroomId);

            return chatMessages;
        } catch (Exception e){
            // EXCEPTION
            System.out.println(e);
        }
        return null;
    }
}
