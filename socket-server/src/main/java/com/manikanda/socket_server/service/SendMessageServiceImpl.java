package com.manikanda.socket_server.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import com.manikanda.message_service.MessageServiceGrpc;

import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;

import com.manikanda.message_service.MessageSendRequest;
import com.manikanda.message_service.MessageSendResponse;

@Service
@RequiredArgsConstructor
public class SendMessageServiceImpl extends MessageServiceGrpc.MessageServiceImplBase {
    
    private final SimpMessagingTemplate messagingTemplate;

    @Override
    public void sendMessage(MessageSendRequest request, StreamObserver<MessageSendResponse> responseObserver) {
        System.out.println("Sending " + request.getMessageContent() +" in Chat Room: " + request.getChatRoomId());
        messagingTemplate.convertAndSend("/topic/chat-room/"+request.getChatRoomId(), request.getMessageContent());
        MessageSendResponse response =
                MessageSendResponse.newBuilder()
                        .setSuccess(true)
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
