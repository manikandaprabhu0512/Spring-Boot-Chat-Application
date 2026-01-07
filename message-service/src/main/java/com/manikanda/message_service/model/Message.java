package com.manikanda.message_service.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "messages")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Message {

    @Id
    private String id;

    private Long senderId;

    private Long chatRoomId;

    @Builder.Default
    private MessageType type = MessageType.TEXT;

    private String content;

    @Builder.Default
    private MessageStatus status = MessageStatus.SENT;

    @Builder.Default
    private Boolean isEdited = false;

    @Indexed
    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    public enum MessageType {
        TEXT,
        IMAGE,
        VIDEO,
        DOCUMENT,
        LOCATION,
        VOICE
    }

    public enum MessageStatus {
        SENT,
        DELIVERED,
        READ
    }

}
