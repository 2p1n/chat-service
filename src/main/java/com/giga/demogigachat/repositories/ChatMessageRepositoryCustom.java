package com.giga.demogigachat.repositories;

import com.giga.demogigachat.model.ChatMessage;
import com.giga.demogigachat.model.ChatRoom;

import java.time.LocalDateTime;
import java.util.List;

public interface ChatMessageRepositoryCustom {

    public List<ChatMessage> getNextXLatestMessagesInChatBeforeTimestamp(LocalDateTime timestamp, int numberOfMessages, String chatroomId);
}
