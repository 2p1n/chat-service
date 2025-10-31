package com.giga.demogigachat.repositories;

import com.giga.demogigachat.model.ChatRoom;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.time.LocalDateTime;
import java.util.List;

public class ChatRoomRepositoryImpl implements ChatRoomRepositoryCustom{

    @Autowired
    MongoTemplate mongoTemplate;

    @Override
    public List<ChatRoom> getNextXLatestUpdatedChatRooms(LocalDateTime timestamp, int numberOfChatRooms) {
        Query query = new Query();
        query.addCriteria(Criteria.where("updatedAt").lt(timestamp));
        query.with(Sort.by(Sort.Direction.DESC, "updatedAt"));
        query.limit(numberOfChatRooms);

        return mongoTemplate.find(query, ChatRoom.class);
    }

    @Override
    public List<ChatRoom> getNextXLatestUpdatedChatRoomsForUser(LocalDateTime timestamp, int numberOfChatRooms, String userId) {
        Query query = new Query();
        query.addCriteria(Criteria.where("updatedAt").lt(timestamp));
        query.addCriteria(Criteria.where("users").is(userId));
        query.with(Sort.by(Sort.Direction.DESC, "updatedAt"));
        query.limit(numberOfChatRooms);

        return mongoTemplate.find(query, ChatRoom.class);
    }

    @Override
    public void addUsersToChatRoom(String chatRoomId, List<String> userIds) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(chatRoomId));
        Update update = new Update();
        update.addToSet("users").each(userIds);

        mongoTemplate.updateFirst(query, update, ChatRoom.class);
    }

    @Override
    public void removeUsersFromChatRoom(String chatRoomId, List<String> userIds) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(chatRoomId));
        Update update = new Update();
        Object[] ids = new Object[userIds.size()];
        userIds.toArray(ids);
        update.pullAll("users", ids);

        mongoTemplate.updateFirst(query, update, ChatRoom.class);
    }
}
