package com.websocket.Controller;

import com.websocket.Entity.Message;
import com.websocket.Entity.Room;
import com.websocket.Repo.roomRepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
@CrossOrigin(origins = "*")
public class RoomController {
    //create a room
    private final roomRepo repo;

    public RoomController(roomRepo repo) {
        this.repo = repo;
    }
    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody String roomId){
        if(repo.findByRoomId(roomId)!=null){
            return ResponseEntity.badRequest().body("Room already exist");
        }
        Room room=new Room();
        room.setRoomId(roomId);
        Room savedRoom=repo.save(room);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRoom);
    }

    //join the room
    @GetMapping("/{roomId}")
    public ResponseEntity<?> joinRoom(@PathVariable String roomId){
        Room find=repo.findByRoomId(roomId);
        if(find!=null) {
            return ResponseEntity.ok(find);
        }
        else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Room is not exist");
        }
    }

    //get the message
    @GetMapping("/{roomId}/message")
    public ResponseEntity<List<Message>>getMessage(@PathVariable String roomId,
                                                   @RequestParam(value = "page",defaultValue = "0",required = false) int page,
                                                   @RequestParam(value = "size", defaultValue = "20",required = false) int size
    ){
        Room room= repo.findByRoomId(roomId);
        if(room==null){
            return ResponseEntity.badRequest().build();
        }
        else{
            List<Message>messages=room.getMessage();
            int start=Math.max(0,messages.size()-(page+1)*size);
            int end=Math.min(messages.size(),start+size);
            List<Message>paginated= messages.subList(start,end);
            return ResponseEntity.ok(paginated);

        }
    }
}
