package com.manikanda.message_service.controller;

import org.springframework.web.bind.annotation.RestController;

import com.manikanda.message_service.dto.MessageRequest;
import com.manikanda.message_service.dto.MessageResponse;
import com.manikanda.message_service.service.MessageService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/message")
public class MessageController {

    private final MessageService messageService;

    @PostMapping("/{chatRoomId}/send-message")
    public ResponseEntity<MessageResponse> sendMessage(@RequestHeader(value = "X-Auth-ID", required = false) String authId, @PathVariable Long chatRoomId, @RequestBody MessageRequest request) {
        try {
            MessageResponse response = messageService.sendMessage(Long.parseLong(authId), chatRoomId, request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<MessageResponse> findMessage(@PathVariable String id) {
        return messageService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.badRequest().build());
        
    }
    
    

}
