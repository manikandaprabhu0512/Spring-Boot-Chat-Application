package com.manikanda.message_service.dto;

import java.time.LocalDateTime;

import com.manikanda.message_service.model.Message;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageResponse {

    private Long senderId;
    private Long chatRoomId;
    private Message.MessageType type;
    private String content;
    private Message.MessageStatus status;
    private Boolean isEdited;
    private LocalDateTime createdAt;

}
