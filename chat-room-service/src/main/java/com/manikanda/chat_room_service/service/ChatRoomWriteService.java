package com.manikanda.chat_room_service.service;

import com.manikanda.chat_room_service.dto.ChatRoomRequest;
import com.manikanda.chat_room_service.dto.ChatRoomResponse;

public interface ChatRoomWriteService {

    ChatRoomResponse create(Long userId, ChatRoomRequest request);
    ChatRoomResponse update(Long authId, ChatRoomRequest request);
    void delete(Long id);
    Boolean toggleRoomType(Long authId, Long id);
    Boolean removeUser(Long authId, Long userId, Long chatRoomId);

}
