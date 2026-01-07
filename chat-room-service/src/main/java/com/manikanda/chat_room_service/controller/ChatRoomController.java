package com.manikanda.chat_room_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manikanda.chat_room_service.dto.ChatRoomRequest;
import com.manikanda.chat_room_service.dto.ChatRoomResponse;
import com.manikanda.chat_room_service.service.ChatRoomService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/chat-room")
public class ChatRoomController {

    private final ChatRoomService chatRoomService;

    @PostMapping("/create")
    public ResponseEntity<ChatRoomResponse> create(@Valid @RequestHeader(value = "X-Auth-ID", required = false) String authId, @RequestBody ChatRoomRequest request) {
        System.out.println("AuthId: "+ Long.parseLong(authId));
        try {
            ChatRoomResponse response = chatRoomService.create(Long.parseLong(authId), request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ChatRoomResponse> findById(@PathVariable Long id) {
        return chatRoomService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/update")
    public ResponseEntity<ChatRoomResponse> update(@RequestHeader(value = "X-Auth-ID", required = false) String authId, @RequestBody ChatRoomRequest request) {
        try {
            ChatRoomResponse response = chatRoomService.update(Long.parseLong(authId), request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PatchMapping("{id}/toggle")
    public ResponseEntity<Boolean> toogleRoomType(@RequestHeader(value = "X-Auth-ID", required = false) String authId, @PathVariable Long id) {
        Boolean success = chatRoomService.toggleRoomType(Long.parseLong(authId), id);
        return ResponseEntity.ok(success);
    }

    @DeleteMapping("{userId}/remove/{chatRoomId}")
    public ResponseEntity<Boolean> removeUser(@RequestHeader(value = "X-Auth-ID", required = false) String authId, @PathVariable Long userId, @PathVariable Long chatRoomId) {
        Boolean success = chatRoomService.removeUser(Long.parseLong(authId), userId, chatRoomId);
        return ResponseEntity.ok(success);
    }
    
    
}
