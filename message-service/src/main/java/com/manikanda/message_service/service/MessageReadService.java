package com.manikanda.message_service.service;

import java.util.Optional;

import com.manikanda.message_service.dto.MessageResponse;

public interface MessageReadService {

    Optional<MessageResponse> findById(String id);

}
