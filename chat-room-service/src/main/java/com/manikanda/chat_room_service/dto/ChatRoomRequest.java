package com.manikanda.chat_room_service.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatRoomRequest {
    
    private Long chatRoomId;
    private String chatRoomName;
    @Max(value = 100)
    private Integer maxNumberofUsers;
    @Min(value = 10)
    private Integer chatRoomLife;
    private Double chatRoomLatitude;
    private Double chatRoomLongitude;
    
}
