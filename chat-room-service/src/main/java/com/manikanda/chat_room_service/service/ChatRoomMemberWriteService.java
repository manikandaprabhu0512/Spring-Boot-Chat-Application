package com.manikanda.chat_room_service.service;

import com.manikanda.chat_room_service.dto.ChatRoomMemberResponse;

public interface ChatRoomMemberWriteService {

    ChatRoomMemberResponse joinRoom(Long authId, Long id);

    boolean leaveRoom(Long authId, Long id);

}
