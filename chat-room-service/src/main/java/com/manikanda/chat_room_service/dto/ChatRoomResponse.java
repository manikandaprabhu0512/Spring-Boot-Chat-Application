package com.manikanda.chat_room_service.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatRoomResponse {

    private Long id;
    private Long userId;
    private String chatRoomName;
    private String chatRoomAvatar;
    private Integer maxNumberofUsers;
    private Double chatRoomLatitude;
    private Double chatRoomLongitude;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;

}
