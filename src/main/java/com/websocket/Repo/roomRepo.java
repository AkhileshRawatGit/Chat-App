package com.websocket.Repo;

import com.websocket.Entity.Room;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface roomRepo extends MongoRepository<Room,String> {
    //get room using roomId
    Room findByRoomId(String roomId);
}
