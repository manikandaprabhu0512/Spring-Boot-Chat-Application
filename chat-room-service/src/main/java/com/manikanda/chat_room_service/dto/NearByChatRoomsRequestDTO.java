package com.manikanda.chat_room_service.dto;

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
public class NearByChatRoomsRequestDTO {

    private Double latitude;
    private Double longitude;
    private Double radius;

}
