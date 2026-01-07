package com.manikanda.chat_room_service.mapper;

import org.springframework.stereotype.Component;

import com.manikanda.chat_room_service.dto.ChatRoomMemberResponse;
import com.manikanda.chat_room_service.model.ChatRoomMember;

@Component
public class ChatRoomMemberMapper {

    public ChatRoomMember toEntity(Long id, Long userId) {
        return ChatRoomMember.builder()
            .userId(userId)
            .chatRoomId(id)
            .role(ChatRoomMember.MemberRole.MEMBER)
            .build();
        }

    public ChatRoomMemberResponse toResponse(ChatRoomMember chatRoomMember) {
        return ChatRoomMemberResponse.builder()
            .userId(chatRoomMember.getUserId())
            .chatRoomId(chatRoomMember.getChatRoomId())
            .role(chatRoomMember.getRole())
            .joinedAt(chatRoomMember.getJoinedAt())
            .build();
    }


}
