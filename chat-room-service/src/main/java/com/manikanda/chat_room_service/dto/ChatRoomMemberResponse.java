package com.manikanda.chat_room_service.dto;

import java.time.LocalDateTime;

import com.manikanda.chat_room_service.model.ChatRoomMember;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatRoomMemberResponse {

    private Long userId;
    private Long chatRoomId;
    private ChatRoomMember.MemberRole role;
    private LocalDateTime joinedAt;

}
