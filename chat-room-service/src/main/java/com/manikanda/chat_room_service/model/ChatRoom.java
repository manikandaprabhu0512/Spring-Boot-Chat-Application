package com.manikanda.chat_room_service.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "chat_room")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ownerId;

    @Column(nullable = false, unique = true, length = 100)
    private String chatRoomName;

    private String chatRoomAvatarPublicId;

    @Column(nullable = false)
    private Integer maxNumberofUsers;

    @Column(nullable = false)
    private Integer chatRoomLife;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ChatRoomType type = ChatRoomType.PUBLIC;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ChatRoomStatus status = ChatRoomStatus.ACTIVE;

    private Double chatRoomLatitude;

    private Double chatRoomLongitude;

    @Column(nullable = false)
    private LocalDateTime expiredAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void createdAt() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
        if(this.chatRoomLife != null && this.chatRoomLife > 0) {
            this.expiredAt = createdAt.plusMinutes(chatRoomLife);
        }
    }

    @PreUpdate
    public void updatedAt() {
        this.updatedAt = LocalDateTime.now();
    }

    @Transient
    public boolean isExpired() {
        return this.expiredAt != null && LocalDateTime.now().isAfter(expiredAt);
    }

    public enum ChatRoomStatus {
        ACTIVE,
        EXPIRED,
        ARCHIVED,
    }

    public enum ChatRoomType {
        PUBLIC,
        PRIVATE,
    }
}
