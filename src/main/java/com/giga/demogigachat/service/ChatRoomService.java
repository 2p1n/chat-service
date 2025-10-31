package com.giga.demogigachat.service;

import com.giga.demogigachat.model.ChatRoom;
import com.giga.demogigachat.repositories.ChatRoomRepository;
import com.giga.demogigachat.repositories.ChatRoomRepositoryImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.NOT_FOUND;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChatRoomService {

    public static final String DATABASE_DATEFORMAT_STRING = "yyyy-MM-d'T'HH:mm:ss.SSSSSS";
    private final ChatRoomRepository chatRoomRepository;
    private final ChatRoomRepositoryImpl chatRoomRepositoryImpl;

    @Autowired
    private MongoTemplate mongoTemplate;

    public ChatRoom saveChatRoom(ChatRoom chatRoom){
        return chatRoomRepository.save(chatRoom);
    }

    public void updateChatRoomLastMessageDate(String chatroomId, LocalDateTime localDateTime){
        Query query = new Query(Criteria.where("id").is(chatroomId));
        Update update = new Update()
                .set("updatedAt", localDateTime);
        mongoTemplate.updateFirst(query, update,ChatRoom.class);
    }

    public List<ChatRoom> getChatRooms(){
        return chatRoomRepository.findAll();
    }

    public ChatRoom getChatRoomByID(String id){
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(id);
        if (chatRoom.isPresent()){
            return chatRoom.get();
        } else {
            throw new ResponseStatusException(NOT_FOUND, "Chatroom does not exist.");
        }
    }

    public List<ChatRoom> getNextXLatestUpdatedChatRooms(LocalDateTime timestamp, int numberOfRows){
        return chatRoomRepositoryImpl.getNextXLatestUpdatedChatRooms(timestamp, numberOfRows);
    }

    public List<ChatRoom> getNextXLatestUpdatedChatRoomsForUser(LocalDateTime timestamp, int numberOfRows, String userId){
        return chatRoomRepositoryImpl.getNextXLatestUpdatedChatRoomsForUser(timestamp, numberOfRows, userId);
    }

    public List<ChatRoom> getChatRoomsBefore(LocalDateTime timestamp){
        return chatRoomRepository.findTop10ByUpdatedAtBeforeOrderByUpdatedAtDesc(timestamp);
    }

    public void addNewChatRoom(ChatRoom chatRoom) {
        chatRoomRepository.save(chatRoom);
    }

    public void addUsersToChatRoom(String chatRoomId,List<String> userIds){
        chatRoomRepositoryImpl.addUsersToChatRoom(chatRoomId, userIds);
    }

    public void removeUsersFromChatRoom(String chatRoomId, List<String> userIds){
        chatRoomRepositoryImpl.removeUsersFromChatRoom(chatRoomId, userIds);
    }

    public void deleteChatRoom(String id){
        chatRoomRepository.deleteById(id);
    }

    public void updateChatRoomName(String id, String newName){
        Optional<ChatRoom> chatRoom = chatRoomRepository.findById(id);
        if (chatRoom.isPresent()){
            chatRoom.get().setChatRoomName(newName);
            chatRoom.get().setUpdatedAt();
            chatRoomRepository.save(chatRoom.get());
        } else {
            throw new ResponseStatusException(NOT_FOUND, "Chatroom does not exist.");
        }
    }
}
