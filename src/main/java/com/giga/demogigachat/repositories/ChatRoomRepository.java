package com.giga.demogigachat.repositories;

import com.giga.demogigachat.model.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long>{

    /*
    To  be deleted!
    @Query("SELECT room FROM ChatRoom room ORDER BY room.updatedAt DESC FETCH FIRST :numberOfRows ROWS ONLY")
    List<ChatRoom> getFirstXLatestUpdatedChatRooms(@Param("numberOfRows") int numberOfRows);
    */

    // Query for the next X amount of chatrooms which are older than the given timestamp based on their updatedAt value
    @Query("SELECT room FROM ChatRoom room WHERE room.updatedAt < :timestamp ORDER BY room.updatedAt DESC FETCH FIRST :numberOfRows ROWS ONLY")
    List<ChatRoom> getNextXLatestUpdatedChatRooms(@Param("timestamp") LocalDateTime timestamp, @Param("numberOfRows") int numberOfRows);


}
