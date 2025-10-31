package com.giga.demogigachat.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.giga.demogigachat.service.ChatRoomService;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

@Setter
@Getter
@Data
@Builder
@Jacksonized
@Document(collection = "chatmessages")
public class ChatMessage {

    @Id
    private String id;

    private String nickname;
    private String message;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = ChatRoomService.DATABASE_DATEFORMAT_STRING)
    private LocalDateTime timestamp;
    private String chatroomId;

    @Override
    public String toString() {
        return "ChatMessage{" +
                "id='" + id + '\'' +
                ", nickname='" + nickname + '\'' +
                ", message='" + message + '\'' +
                ", timestamp=" + timestamp +
                ", chatroomId='" + chatroomId + '\'' +
                '}';
    }
}

