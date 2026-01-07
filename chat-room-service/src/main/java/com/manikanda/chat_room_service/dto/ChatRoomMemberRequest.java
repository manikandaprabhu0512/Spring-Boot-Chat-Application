package com.manikanda.chat_room_service.dto;

import jakarta.validation.constraints.Null;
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
public class ChatRoomMemberRequest {

    @Null(message = "Need the ChatRoomId")
    private Long ChatRoomId;

}
