package com.giga.demogigachat.controller;

import com.giga.demogigachat.model.ChatRoom;
import com.giga.demogigachat.service.ChatRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping(path = "api/v1/chatroom")
@RequiredArgsConstructor
public class ChatRoomController {
    private final ChatRoomService chatRoomService;
    //    private static final String timestampCeiling = "2300-01-01T01:01:01.000000";

    //    Creates a chatroom in the database with the name given as a parameter
    @PostMapping("/create")
    public void createChatRoom (@RequestBody ChatRoom chatRoom){
        chatRoomService.addNewChatRoom(chatRoom);
    }

    @PostMapping("/updatename/{id}/{newName}")
    public void changeChatRoomName(@PathVariable("id") String id, @PathVariable("newName") String newName){
        chatRoomService.updateChatRoomName(id, newName);
    }

    @GetMapping("/{id}")
    public ChatRoom getChatRoomByID(@PathVariable("id") String id){
        return chatRoomService.getChatRoomByID(id);
    }

    //Returns all chatrooms from database
    @GetMapping("/getchatrooms")
    public List<ChatRoom> getChatRooms(){
        return chatRoomService.getChatRooms();
    }

    /*
        Receives a timestamp, converts it to LocalDateTime, and returns the next X amount of
        ChatRoom objects which were updated before the timestamp, if it can't, it returns a null object.
        Format of JSON RequestBody:
        {
            "timestamp": "2025-09-24T19:18:58.489624"
        }
     */
    @GetMapping("/getChatRoomsBeforeTimestamp")
    public List<ChatRoom> getChatRoomsBefore (@RequestBody Map<String,String> timestamp){
        try{
            LocalDateTime dateTime = LocalDateTime.parse(timestamp.get("timestamp"), DateTimeFormatter.ofPattern(ChatRoomService.DATABASE_DATEFORMAT_STRING) );
            List<ChatRoom> chatRooms = chatRoomService.getNextXLatestUpdatedChatRooms(dateTime, 10);
            return chatRooms;
        } catch (Exception e){
            // EXCEPTION
            System.out.println(e);
        }
        return null;
    }

    /*
        Receives a timestamp and a user id as path variables, converts the timestamp to LocalDateTime, and returns the next X amount of
        ChatRoom objects which were updated before the timestamp in descending order, where the user id is listed in the chatroom's users list, if it can't, it returns a null object.
        Format of timestamp is determined by the DATABASE_DATEFORMAT_STRING data member of ChatRoomService.
     */
    @GetMapping("/getChatRoomsBeforeTimestampForUser/{timestamp}/{userId}")
    public List<ChatRoom> getChatRoomsBeforeTimestampForUser (@PathVariable("timestamp") String timestamp, @PathVariable("userId") String userId){
        try{
            LocalDateTime dateTime = LocalDateTime.parse(timestamp, DateTimeFormatter.ofPattern(ChatRoomService.DATABASE_DATEFORMAT_STRING) );
            List<ChatRoom> chatRooms = chatRoomService.getNextXLatestUpdatedChatRoomsForUser(dateTime, 10, userId);
            return chatRooms;
        } catch (Exception e){
            // EXCEPTION
            System.out.println(e);
        }
        return null;
    }

    @PostMapping("addUsersToChatRoom")
    public void addUsersToChatRoom(@RequestBody Map<String, Object> payload){
        try {
            String chatRoomId = (String) payload.get("chatRoomId");
            List<String> userIds = (List<String>) payload.get("userIds");

            chatRoomService.addUsersToChatRoom(chatRoomId, userIds);
        } catch (Exception e){
            System.out.println(e);
        }
    }

    @DeleteMapping("removeUsersFromChatRoom")
    public void removeUsersFromChatRoom(@RequestBody Map<String, Object> payload){
        try {
            String chatRoomId = (String) payload.get("chatRoomId");
            List<String> userIds = (List<String>) payload.get("userIds");
            chatRoomService.removeUsersFromChatRoom(chatRoomId, userIds);
        } catch (Exception e){
            System.out.println(e);
        }
    }

    @DeleteMapping("/{id}")
    public void deleteChatRoom(@PathVariable("id") String id){
        chatRoomService.deleteChatRoom(id);
    }
}
