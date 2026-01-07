package com.manikanda.chat_room_service.service;

import java.util.Optional;

import com.manikanda.chat_room_service.dto.ChatRoomResponse;

public interface ChatRoomReadService {

    Optional<ChatRoomResponse> findById(Long id);


}
