package com.giga.demogigachat.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.giga.demogigachat.service.ChatRoomService;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Setter
@Getter
@Entity
@NoArgsConstructor
public class ChatRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String chatRoomName;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = ChatRoomService.DATABASE_DATEFORMAT_STRING)
    private LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = ChatRoomService.DATABASE_DATEFORMAT_STRING)

    private LocalDateTime updatedAt;

    //@JsonCreator: tune the constructor used in deserialization of JSON
    @JsonCreator
    public ChatRoom(@JsonProperty("chatRoomName") String chatRoomName){
        this.chatRoomName = chatRoomName;
        this.createdAt = LocalDateTime.now().truncatedTo(ChronoUnit.MICROS);
        this.updatedAt = this.createdAt;
    }

    public void setUpdatedAt() {
        this.updatedAt = LocalDateTime.now().truncatedTo(ChronoUnit.MICROS);
    }

    @Override
    public String toString() {
        return "ChatRoom{" +
                "id=" + id +
                ", chatRoomName='" + chatRoomName + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
