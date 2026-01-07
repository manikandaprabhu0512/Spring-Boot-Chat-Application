package com.manikanda.chat_room_service.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.manikanda.chat_room_service.dto.ChatRoomMemberResponse;
import com.manikanda.chat_room_service.mapper.ChatRoomMemberMapper;
import com.manikanda.chat_room_service.model.ChatRoom;
import com.manikanda.chat_room_service.model.ChatRoomMember;
import com.manikanda.chat_room_service.repo.ChatRoomMemberRepo;
import com.manikanda.chat_room_service.repo.ChatRoomRepo;
import com.manikanda.chat_room_service.service.ChatRoomMemberService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ChatRoomMemberImpl implements ChatRoomMemberService{

    private final ChatRoomMemberRepo chatRoomMemberRepo;

    private final ChatRoomRepo chatRoomRepo;

    private final ChatRoomMemberMapper chatRoomMemberMapper;

    @Transactional
    @Override
    public ChatRoomMemberResponse joinRoom(Long userId, Long chatRoomId) {
        

        if(chatRoomMemberRepo.existsByUserIdAndChatRoomId(userId, chatRoomId)) {
            throw new IllegalStateException("User is already a member of the room");
        }

        System.out.println("User is not member of the room");

        ChatRoom chatRoom = chatRoomRepo.findById(chatRoomId).orElseThrow(() -> new IllegalArgumentException("No ChatRoom found on id: " + chatRoomId));

        System.out.println("ChatRoom Exists");

        if(chatRoom.isExpired()) {
            System.out.println("ChatRoom Expired");
            throw new IllegalAccessError("Chatroom doesn't exists");
        }

        if(chatRoom.getType().equals(ChatRoom.ChatRoomType.PRIVATE)) {
            throw new IllegalAccessError("Unable to Join the room");
        }

        System.out.println("ChatRoom is public");

        //TODO: Send request to admin / owner to allow the user to join the room.

        ChatRoomMember chatRoomMember = chatRoomMemberMapper.toEntity(chatRoomId, userId);

        System.out.println("Mapped to chatRoom member");

        ChatRoomMember savedChatRoomMember = chatRoomMemberRepo.save(chatRoomMember);

        System.out.println("ChatRoomMember is saved");

        return chatRoomMemberMapper.toResponse(savedChatRoomMember);
    }

    @Override
    public boolean leaveRoom(Long userId, Long chatRoomId) {

        if(!chatRoomMemberRepo.existsByUserIdAndChatRoomId(userId, chatRoomId)) {
            throw new IllegalStateException("User is doesnot exists in the room");
        }

        chatRoomMemberRepo.deleteByUserIdAndChatRoomId(userId, chatRoomId);

        return true;
    }

}
