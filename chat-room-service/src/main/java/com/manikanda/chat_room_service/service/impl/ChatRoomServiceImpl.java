package com.manikanda.chat_room_service.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.manikanda.chat_room_service.dto.ChatRoomRequest;
import com.manikanda.chat_room_service.dto.ChatRoomResponse;
import com.manikanda.chat_room_service.mapper.ChatRoomMapper;
import com.manikanda.chat_room_service.model.ChatRoom;
import com.manikanda.chat_room_service.model.ChatRoomMember;
import com.manikanda.chat_room_service.repo.ChatRoomMemberRepo;
import com.manikanda.chat_room_service.repo.ChatRoomRepo;
import com.manikanda.chat_room_service.service.ChatRoomService;
import com.manikanda.chat_room_service.service.LocationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ChatRoomServiceImpl implements ChatRoomService{
    
    private final ChatRoomRepo chatRoomRepo;

    private final ChatRoomMemberRepo chatRoomMemberRepo;

    private final ChatRoomMapper chatRoomMapper;

    private final LocationService locationService;
    
    @Override
    public Optional<ChatRoomResponse> findById(Long id) {
        return chatRoomRepo.findById(id).map(chatRoomMapper::toChatResponse);
    }

    @Override
    public ChatRoomResponse create(Long ownerId, ChatRoomRequest request) {

        ChatRoom chatRoom = chatRoomMapper.toEntity(ownerId, request);
        ChatRoom savedChatRoom = chatRoomRepo.save(chatRoom);

        System.out.println("ChatRoom Saved to DB");

        locationService.saveChatRoomLocation(savedChatRoom);

        System.out.println("Chatroom saved to Redis");
        
        ChatRoomMember chatRoomMember = ChatRoomMember.builder()
                                            .userId(ownerId)
                                            .chatRoomId(savedChatRoom.getId())
                                            .role(ChatRoomMember.MemberRole.ADMIN)
                                            .build();

        chatRoomMemberRepo.save(chatRoomMember);

        return chatRoomMapper.toChatResponse(savedChatRoom);
    }


    @Override
    public ChatRoomResponse update(Long ownerId, ChatRoomRequest request) {
        ChatRoom chatRoom = chatRoomRepo.findById(request.getChatRoomId()).orElseThrow(() -> new IllegalArgumentException("Chat Room with Id: "+ request.getChatRoomId() + " is not found"));

        if(!chatRoom.getOwnerId().equals(ownerId)) {
            throw new IllegalAccessError("Unauthenticated access");
        }

        chatRoomMapper.update(chatRoom, request);
        ChatRoom savedChatRoom = chatRoomRepo.save(chatRoom);

        return chatRoomMapper.toChatResponse(savedChatRoom);
    }

    @Override
    public void delete(Long id) {
        ChatRoom chatRoom = chatRoomRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Chat Room with Id: "+ id + " is not found"));
        
        // if(!chatRoom.getOwnerId().equals(ownerId)) {
        //     throw new IllegalAccessError("You are not allowed to delete this chat room");
        // }

        chatRoomRepo.deleteById(id);
    }

    @Override
    public Boolean toggleRoomType(Long ownerId, Long id) {
        ChatRoom chatRoom = chatRoomRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Chat Room with Id: "+ id + " is not found"));

        if(!chatRoom.getOwnerId().equals(ownerId)) {
            throw new IllegalAccessError("You are not allowed to Change the type of this chat room");
        }

        ChatRoom.ChatRoomType type = chatRoom.getType();

        if(type == ChatRoom.ChatRoomType.PRIVATE) {
            chatRoom.setType(ChatRoom.ChatRoomType.PUBLIC);
        } else {
            chatRoom.setType(ChatRoom.ChatRoomType.PRIVATE);
        }

        chatRoomRepo.save(chatRoom);

        return true;
    }

    @Transactional
    @Override
    public Boolean removeUser(Long ownerId, Long userId, Long chatRoomId) {
        ChatRoom chatRoom = chatRoomRepo.findById(chatRoomId).orElseThrow(() -> new IllegalArgumentException("Chat Room with Id: "+ chatRoomId + " is not found"));

        if(!chatRoom.getOwnerId().equals(ownerId)) {
            throw new IllegalAccessError("You are not allowed to remove users from this chat room");
        }

        chatRoomMemberRepo.deleteByUserIdAndChatRoomId(userId, chatRoomId);

        return true;
    }

    


}
