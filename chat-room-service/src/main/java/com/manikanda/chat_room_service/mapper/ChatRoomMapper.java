package com.manikanda.chat_room_service.mapper;

import org.springframework.stereotype.Component;

import com.manikanda.chat_room_service.dto.ChatRoomRequest;
import com.manikanda.chat_room_service.dto.ChatRoomResponse;
import com.manikanda.chat_room_service.model.ChatRoom;

@Component
public class ChatRoomMapper {

    public ChatRoomResponse toChatResponse(ChatRoom chatRoom) {
        return ChatRoomResponse.builder()
            .id(chatRoom.getId())
            .userId(chatRoom.getOwnerId())
            .chatRoomName(chatRoom.getChatRoomName())
            .chatRoomAvatar(chatRoom.getChatRoomAvatarPublicId())
            .maxNumberofUsers(chatRoom.getMaxNumberofUsers())
            .chatRoomLatitude(chatRoom.getChatRoomLatitude())
            .chatRoomLongitude(chatRoom.getChatRoomLongitude())
            .createdAt(chatRoom.getCreatedAt())
            .expiresAt(chatRoom.getExpiredAt())
            .build();

    }

    public ChatRoom toEntity(Long id, ChatRoomRequest request) {
        return ChatRoom.builder()
            .ownerId(id)
            .chatRoomName(request.getChatRoomName())
            .maxNumberofUsers(request.getMaxNumberofUsers())
            .chatRoomLife(request.getChatRoomLife())
            .chatRoomLatitude(request.getChatRoomLatitude())
            .chatRoomLongitude(request.getChatRoomLongitude())
            .build();

    }

    public void update(ChatRoom chatRoom, ChatRoomRequest request) {
        if(request.getChatRoomName() != null && !request.getChatRoomName().isBlank()) {
            chatRoom.setChatRoomName(request.getChatRoomName());
        }
        
        if(request.getMaxNumberofUsers() != null) {
            chatRoom.setChatRoomName(request.getChatRoomName());
        }

        if(request.getChatRoomLife() != null) {
            chatRoom.setChatRoomLife(request.getChatRoomLife());
        }

        if(request.getChatRoomLatitude() != null) {
            chatRoom.setChatRoomLatitude(request.getChatRoomLatitude());
        }

        if(request.getChatRoomLongitude() != null) {
            chatRoom.setChatRoomLongitude(request.getChatRoomLongitude());
        }
    }

}
