package com.manikanda.message_service.mapper;

import org.springframework.stereotype.Component;

import com.manikanda.message_service.dto.MessageRequest;
import com.manikanda.message_service.dto.MessageResponse;
import com.manikanda.message_service.model.Message;

@Component
public class MessageMapper {

    public Message toMessage(Long senderId, Long chatRoomId, MessageRequest request) {
        return Message.builder()
            .senderId(senderId)
            .chatRoomId(chatRoomId)
            .type(request.getType())
            .content(request.getContent())
            .build();
    }

    public MessageResponse toResponse(Message message) {
        return MessageResponse.builder()
            .senderId(message.getSenderId())
            .chatRoomId(message.getChatRoomId())
            .type(message.getType())
            .status(message.getStatus())
            .isEdited(message.getIsEdited())
            .createdAt(message.getCreatedAt())
            .build();
    }

}
