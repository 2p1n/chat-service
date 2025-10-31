package com.giga.demogigachat.repositories;

import com.giga.demogigachat.model.ChatMessage;
import com.giga.demogigachat.model.ChatRoom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.time.LocalDateTime;
import java.util.List;

public class ChatMessageRepositoryImpl implements ChatMessageRepositoryCustom{

    @Autowired
    MongoTemplate mongoTemplate;

    @Override
    public List<ChatMessage> getNextXLatestMessagesInChatBeforeTimestamp(LocalDateTime timestamp, int numberOfMessages, String chatroomId) {
        Query query = new Query();
        query.addCriteria(Criteria.where("chatroomId").is(chatroomId));
        query.addCriteria(Criteria.where("timestamp").lt(timestamp));
        query.with(Sort.by(Sort.Direction.DESC, "updatedAt"));
        query.limit(numberOfMessages);

        return mongoTemplate.find(query, ChatMessage.class);
    }
}
