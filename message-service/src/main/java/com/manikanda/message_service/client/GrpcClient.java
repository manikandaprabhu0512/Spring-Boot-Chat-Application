package com.manikanda.message_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.manikanda.message_service.MessageSendRequest;
import com.manikanda.message_service.MessageSendResponse;
import com.manikanda.message_service.MessageServiceGrpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.annotation.PostConstruct;

@Component
public class GrpcClient {

    @Value("${grpc.client.port:9090}")
    private int grpcClientPort;

    @Value("${grpc.client.host:localhost}")
    private String grpcClientHost;

    private ManagedChannel channel;

    private MessageServiceGrpc.MessageServiceBlockingStub messageServiceBlockingStub;

    @PostConstruct
    public void init() {
        channel = ManagedChannelBuilder.forAddress(grpcClientHost, grpcClientPort)
            .usePlaintext()
            .build();

        messageServiceBlockingStub = MessageServiceGrpc.newBlockingStub(channel);
    }

    public Boolean sendMessage(Integer chat_room_id, String message_content) {
        MessageSendRequest request = MessageSendRequest.newBuilder()
            .setChatRoomId(chat_room_id)
            .setMessageContent(message_content)
            .build();

        MessageSendResponse response = messageServiceBlockingStub.sendMessage(request);

        return response.getSuccess();
    }

}
