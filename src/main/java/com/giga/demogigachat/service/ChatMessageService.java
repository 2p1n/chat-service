package com.giga.demogigachat.service;

import com.giga.demogigachat.model.ChatMessage;
import com.giga.demogigachat.repositories.ChatMessageRepository;
import com.giga.demogigachat.repositories.ChatMessageRepositoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatMessageService {

    @Autowired
    private ChatMessageRepository chatMessageRepository;
    @Autowired
    private ChatMessageRepositoryImpl chatMessageRepositoryImpl;

    public ChatMessage saveChatMessage(ChatMessage chatMessage){
        return chatMessageRepository.save(chatMessage);
    }

    public List<ChatMessage> getNextXLatestMessagesInChatBeforeTimestamp(LocalDateTime timestamp, int numberOfMessages, String chatroomId){
        return chatMessageRepositoryImpl.getNextXLatestMessagesInChatBeforeTimestamp(timestamp, numberOfMessages, chatroomId);
    }

}
