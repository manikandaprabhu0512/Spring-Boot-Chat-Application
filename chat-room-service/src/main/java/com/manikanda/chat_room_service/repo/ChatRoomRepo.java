package com.manikanda.chat_room_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manikanda.chat_room_service.model.ChatRoom;
import java.util.Optional;


public interface ChatRoomRepo extends JpaRepository<ChatRoom, Long> {

    Optional<ChatRoom> findById(Long id);

    void deleteById(Long id);

}
