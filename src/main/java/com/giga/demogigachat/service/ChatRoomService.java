package com.giga.demogigachat.service;

import com.giga.demogigachat.model.ChatRoom;
import com.giga.demogigachat.repositories.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class ChatRoomService {
    public static final String DATABASE_DATEFORMAT_STRING = "yyyy-MM-d'T'HH:mm:ss.SSSSSS";
    private final ChatRoomRepository chatRoomRepository;

    public List<ChatRoom> getChatRooms(){
        return chatRoomRepository.findAll();
    }

    public Optional<ChatRoom> getChatRoomByID(long id){
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(id);
        if (chatRoom.isPresent()){
            return chatRoom;
        } else {
            throw new ResponseStatusException(NOT_FOUND, "Chatroom does not exist.");
        }
    }

    /*
    public List<ChatRoom> getFirstXLatestUpdatedChatRooms(int numberOfRows){
        return chatRoomRepository.getFirstXLatestUpdatedChatRooms(numberOfRows);
    }
    */

    public List<ChatRoom> getNextXLatestUpdatedChatRooms(LocalDateTime timestamp, int numberOfRows){
        return chatRoomRepository.getNextXLatestUpdatedChatRooms(timestamp, numberOfRows);
    }

    public void addNewChatroom(ChatRoom chatRoom) {
        chatRoomRepository.save(chatRoom);
    }

    public void deleteChatRoom(long id){
        chatRoomRepository.deleteById(id);
    }

    public void updateChatRoomName(long id, String newName){
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(id);
        if (chatRoom.isPresent()){
            chatRoom.get().setChatRoomName(newName);
            chatRoom.get().setUpdatedAt();
            System.out.println(chatRoom.get().getUpdatedAt());
            chatRoomRepository.save(chatRoom.get());
        } else {
            throw new ResponseStatusException(NOT_FOUND, "Chatroom does not exist.");
        }
    }
}
