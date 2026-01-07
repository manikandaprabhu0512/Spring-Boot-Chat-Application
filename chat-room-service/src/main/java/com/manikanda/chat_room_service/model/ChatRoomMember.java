package com.manikanda.chat_room_service.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "chat_room_member",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"user_id", "chat_room_id"}
    )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatRoomMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long chatRoomId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private MemberRole role = MemberRole.ADMIN;

    @Column(nullable = false)
    private LocalDateTime joinedAt;

    @PrePersist
    public void joinedAt() {
        this.joinedAt = LocalDateTime.now();
    }

    public enum MemberRole {
        OWNER,
        ADMIN,
        MEMBER
    }

}
