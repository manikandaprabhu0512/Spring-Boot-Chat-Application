package com.manikanda.chat_room_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manikanda.chat_room_service.dto.ChatRoomResponse;
import com.manikanda.chat_room_service.dto.NearByChatRoomsRequestDTO;
import com.manikanda.chat_room_service.service.LocationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/location")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    //save chat room location


    @PostMapping("/getNearbyChatRooms")
    public ResponseEntity<List<ChatRoomResponse>> getNearbyChatRooms(@Valid @RequestBody NearByChatRoomsRequestDTO requestDTO) {
        List<ChatRoomResponse> chatRooms = locationService.getNearByChatRooms(requestDTO.getLatitude(), requestDTO.getLongitude(), requestDTO.getRadius());
        return ResponseEntity.ok(chatRooms);
    }

}
