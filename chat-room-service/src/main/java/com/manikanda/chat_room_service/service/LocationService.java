package com.manikanda.chat_room_service.service;

import java.util.List;

import com.manikanda.chat_room_service.dto.ChatRoomResponse;
import com.manikanda.chat_room_service.model.ChatRoom;

public interface LocationService {

    Boolean saveChatRoomLocation(ChatRoom chatRoom);

    List<ChatRoomResponse> getNearByChatRooms(Double latitude, Double longitude, Double radius);

}
