package com.manikanda.message_service.dto;

import com.manikanda.message_service.model.Message;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MessageRequest {

    private Long chatRoomId;
    private Message.MessageType type;
    private String content;

}
