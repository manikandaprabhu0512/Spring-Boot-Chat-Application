package com.manikanda.message_service.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.manikanda.message_service.client.GrpcClient;
import com.manikanda.message_service.dto.MessageRequest;
import com.manikanda.message_service.dto.MessageResponse;
import com.manikanda.message_service.mapper.MessageMapper;
import com.manikanda.message_service.model.Message;
import com.manikanda.message_service.repo.MessageRepo;
import com.manikanda.message_service.service.MessageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class MessageServiceImpl implements MessageService{

    private final GrpcClient grpcClient;

    private final MessageRepo messageRepo;
    
    private final MessageMapper messageMapper;
    
    @Override
    @Transactional(readOnly = true)
    public Optional<MessageResponse> findById(String id) {
        return messageRepo.findById(id).map(messageMapper::toResponse);
    }

    @Override
    public MessageResponse sendMessage(Long id, Long chatRoomId, MessageRequest request) {

        Message message = messageMapper.toMessage(id, chatRoomId, request);
        try {
            Message savedMessage = messageRepo.insert(message);
            grpcClient.sendMessage(Integer.parseInt(chatRoomId.toString()), savedMessage.getContent());
            return messageMapper.toResponse(savedMessage);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }



}
