package com.giga.demogigachat.repositories;

import com.giga.demogigachat.model.ChatRoom;

import java.time.LocalDateTime;
import java.util.List;

public interface ChatRoomRepositoryCustom {

    List<ChatRoom> getNextXLatestUpdatedChatRooms(LocalDateTime timestamp, int numberOfChatRooms);

    List<ChatRoom> getNextXLatestUpdatedChatRoomsForUser(LocalDateTime timestamp, int numberOfChatRooms, String userId);

    void addUsersToChatRoom(String chatRoomId,List<String> userIds);

    void removeUsersFromChatRoom(String chatRoomId,List<String> userIds);
}
