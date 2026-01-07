package com.manikanda.chat_room_service.service.impl;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.geo.Circle;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.GeoResult;
import org.springframework.data.geo.GeoResults;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.connection.RedisGeoCommands.GeoLocation;
import org.springframework.data.redis.core.GeoOperations;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.manikanda.chat_room_service.dto.ChatRoomResponse;
import com.manikanda.chat_room_service.model.ChatRoom;
import com.manikanda.chat_room_service.service.LocationService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RedisLocationServiceImpl implements LocationService{

    private static final String CHATROOM_GEO_OPS_KEY = "chatRoom:geo";

    private static final String CHATROOM_HASH_OPS_KEY = "chatRoom:hash:";
    
    private final StringRedisTemplate stringRedisTemplate;

    @Override
    public Boolean saveChatRoomLocation(ChatRoom chatRoom) {
        GeoOperations<String, String> geoOperations = stringRedisTemplate.opsForGeo();
        HashOperations<String, String, String> hashOperations = stringRedisTemplate.opsForHash();

        System.out.println("Saving in Redis...");
        
        geoOperations.add(CHATROOM_GEO_OPS_KEY, 
            new RedisGeoCommands.GeoLocation<>(chatRoom.getId().toString(), new Point(chatRoom.getChatRoomLongitude(), chatRoom.getChatRoomLatitude()))
        );

        System.out.println("Saved Geo Data");

        String hashKey = CHATROOM_HASH_OPS_KEY+chatRoom.getId();

        Map<String, String> hash = new HashMap<>();
        hash.put("chatRoomName", chatRoom.getChatRoomName());
        hash.put("chatRoomAvatar", chatRoom.getChatRoomAvatarPublicId());
        hash.put("maxNumberofUsers", chatRoom.getMaxNumberofUsers().toString());

        hashOperations.putAll(hashKey, hash);

        System.out.println("Saved Hash Data");

        Integer lifeInMinutes = chatRoom.getChatRoomLife();
        if (lifeInMinutes != null && lifeInMinutes > 0) {
            stringRedisTemplate.expire(
                hashKey,
                Duration.ofMinutes(lifeInMinutes)
            );
        }

        return true;
    }

    @Override
    public List<ChatRoomResponse> getNearByChatRooms(Double latitude, Double longitude, Double radius) {
        GeoOperations<String, String> geoOperations = stringRedisTemplate.opsForGeo();
        HashOperations<String, String, String> hashOperations = stringRedisTemplate.opsForHash();

        Distance circleRadius = new Distance(radius, Metrics.KILOMETERS);

        Circle circle = new Circle(new Point(longitude, latitude), circleRadius);

        GeoResults<GeoLocation<String>> results = geoOperations.radius(CHATROOM_GEO_OPS_KEY, circle);

        System.out.println("found near by chatrooms");

        List<ChatRoomResponse> chatRooms = new ArrayList<>();

        for(GeoResult<GeoLocation<String>> result : results) {
            String roomId = result.getContent().getName();
            Map<String, String> data =
                    hashOperations.entries(CHATROOM_HASH_OPS_KEY + roomId);

            if (data.isEmpty()) continue; // cache miss safety

            chatRooms.add(ChatRoomResponse.builder()
                .id(Long.parseLong(roomId))
                .chatRoomName(data.get("chatRoomName"))
                .chatRoomAvatar(data.get("chatRoomAvatar"))
                .maxNumberofUsers(Integer.parseInt(data.get("maxNumberofUsers")))
                .build()
            );
        }
        System.out.println("Returning Nearby Chatrooms...");

        return chatRooms;
    }

}
