package com.websocket.Controller;

import com.websocket.Entity.Message;
import com.websocket.Entity.Room;
import com.websocket.Repo.roomRepo;
import com.websocket.playload.MessageRequest;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;

@Controller
@CrossOrigin(origins = "*")
public class ChatController {

    private final roomRepo repo;

    public ChatController(roomRepo repo) {
        this.repo = repo;
    }
    @MessageMapping("/sendMessage/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public Message sendMessage(
            @DestinationVariable String roomId,
            @RequestBody MessageRequest request) throws Exception {

        Room room=repo.findByRoomId(roomId);
        Message message=new Message();
        message.setContent(request.getContent());
        message.setSender(request.getSender());
        message.setLocalDateTime(LocalDateTime.now());
        if(room!=null){
            room.getMessage().add(message);
            repo.save(room);
        }
        else{
            throw new Exception("room not found");
        }
        return message;

    }
}
