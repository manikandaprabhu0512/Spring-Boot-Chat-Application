package com.manikanda.chat_room_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manikanda.chat_room_service.model.ChatRoomMember;

@Repository
public interface ChatRoomMemberRepo extends JpaRepository<ChatRoomMember, Long>{

    boolean existsByUserIdAndChatRoomId(Long userid, Long chatRoomId);
    void deleteByUserIdAndChatRoomId(Long userid, Long chatRoomId);

}
