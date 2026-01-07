package com.manikanda.message_service.service;

import com.manikanda.message_service.dto.MessageRequest;
import com.manikanda.message_service.dto.MessageResponse;

public interface MessageWriteService {

    MessageResponse sendMessage(Long authId, Long chatRoomId, MessageRequest request);
}
