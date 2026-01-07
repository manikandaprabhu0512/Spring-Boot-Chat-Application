package com.manikanda.chat_room_service.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manikanda.chat_room_service.dto.ChatRoomMemberResponse;
import com.manikanda.chat_room_service.service.ChatRoomMemberService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;



@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/member")
public class ChatRoomMemberController {

    private final ChatRoomMemberService chatRoomMemberService;

    @PostMapping("/{chatRoomId}/join")
    public ResponseEntity<ChatRoomMemberResponse> joinRoom(@RequestHeader(value = "X-Auth-ID", required = false) String authId, @PathVariable Long chatRoomId) {
        try {
            ChatRoomMemberResponse response = chatRoomMemberService.joinRoom(Long.parseLong(authId), chatRoomId);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{chatRoomId}/leave")
    public ResponseEntity<Boolean> leaveRoom(@RequestHeader(value = "X-Auth-ID", required = false) String authId, @PathVariable Long chatRoomId) {
        try {
            Boolean response = chatRoomMemberService.leaveRoom(Long.parseLong(authId), chatRoomId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

}
