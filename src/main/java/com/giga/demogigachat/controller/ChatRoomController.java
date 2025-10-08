package com.giga.demogigachat.controller;

import com.giga.demogigachat.model.ChatRoom;
import com.giga.demogigachat.service.ChatRoomService;
import lombok.RequiredArgsConstructor;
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
        //System.out.println(chatRoom.toString());
        chatRoomService.addNewChatroom(chatRoom);
    }

    @PostMapping("/updatename/{id}/{newName}")
    public void changeChatRoomName(@PathVariable("id") long id, @PathVariable("newName") String newName){
        chatRoomService.updateChatRoomName(id, newName);
    }

    @GetMapping("/{id}")
    public Optional<ChatRoom> getChatRoomByID(@PathVariable("id") long id){
        //System.out.println(chatRoomService.getChatRoomByID(id));
        return chatRoomService.getChatRoomByID(id);
    }

//     Returns all chatrooms from database
    @GetMapping("/getchatrooms")
    public List<ChatRoom> getChatRooms(){
        return chatRoomService.getChatRooms();
    }

    /*
    To be delete!

    @GetMapping("/getallchatrooms")
    public List<ChatRoom> getAllChatRooms(){
        List<ChatRoom> chatRooms = chatRoomService.getFirstXLatestUpdatedChatRooms(5);
        String date = chatRooms.getLast().getUpdatedAt().toString();
        LocalDateTime dateTime = LocalDateTime.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-d'T'HH:mm:ss.SSSSSS"));
        return chatRooms;
    }
    */

    /*
        Receives a timestamp, converts it to LocalDateTime, and returns the next X amount of
        ChatRoom objects which were updated before the timestamp, if it can't, it returns a null object.
        Format of JSON RequestBody:
        {
            "timestamp": "2025-09-24T19:18:58.489624"
        }
     */
    @GetMapping("/getNextXLatestUpdatedChatRooms")
    public List<ChatRoom> getNextXLatestUpdatedChatRooms(@RequestBody Map<String,String> timestamp) {
        try{
            LocalDateTime dateTime = LocalDateTime.parse(timestamp.get("timestamp"), DateTimeFormatter.ofPattern(ChatRoomService.DATABASE_DATEFORMAT_STRING) );
            List<ChatRoom> chatRooms = chatRoomService.getNextXLatestUpdatedChatRooms(dateTime, 5);
            return chatRooms;
        } catch (Exception e){
            // EXCEPTION
            System.out.println(e);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteChatRoom(@PathVariable("id") long id){
        chatRoomService.deleteChatRoom(id);
    }
}
