# Chat Application – Microservices Architecture

A scalable, real-time chat application inspired by WhatsApp-style messaging, built using **Spring Boot microservices**, **API Gateway**, **JWT authentication**, **WebSockets**, **gRPC** & **Redis**.

---

## Overview

This project focuses on real-world chat system design.

The architecture is designed to support:

- Group chats
- Online and offline users
- Real-time message delivery

---

## Microservices

### 1. API Gateway

**Responsibilities**

- Single public entry point
- JWT validation
- Injects trusted headers
- Routes requests via Eureka

**Injected Headers**

X-Auth-ID: userId

X-Auth-User: username

All downstream services trust these headers.

---

### 2. Auth Service

**Responsibilities**

- User registration
- Login
- JWT generation

**Notes**

- Stateless
- No downstream dependencies

---

### 3. User Service

**Responsibilities**

- User profile management
- Avatar updates
- Account-related operations

---

### 4. ChatRoom Service

**Responsibilities**

- Create public / private chat rooms
- Manage memberships
- Admin and owner roles
- Join / leave rooms

**Core Tables**

- `chat_room`
- `chat_room_member`

---

### 5. Message Service

**Responsibilities**

- Persist messages (source of truth)
- Validate membership (read model / projection)
- Publish message events

**Important Rule**

Messages are always stored, even if users are offline.

---

### 6. WebSocket Service

**Responsibilities**

- Maintain WebSocket connections
- Deliver messages to connected users

---

## Message Flow

### Sending a Message

Client → Gateway → Message Service

WebSocket Service (async)
→ Push message to online users

---

## Location-Based Chat Discovery (Redis GEO)

**Redis is used to find nearby chat rooms**

### Redis Data Structures

- GEO Set: chatroom:geo
- HASH: chatroom:meta:{chatRoomId}

### Query Flow

- GEO radius query returns chatRoom IDs
- HASH lookup fetches chat room metadata
- Response is built without DB calls

---

## Tech Stack

- Java 17+
- Spring Boot
- Spring Cloud Gateway
- Spring Security
- WebSocket (STOMP)
- gRPC
- Redis (GEO + HASH)
- PostgreSQL
- MongoDB (optional for messages)
- Eureka Service Discovery

---

## 🚧 Future Enhancements & Roadmap

### Fully Event-Driven Message Delivery

- Replace direct service calls with a dedicated event bus (Kafka / Redis Streams).
- Message Service publishes immutable `MessageSentEvent`.
- WebSocket Service, Notification Service, and Analytics Service consume events independently.
- Ensures:
  - Loose coupling
  - Fault isolation
  - Easy fan-out to multiple consumers

---

### Efficient Tracking of New Messages

- Enhance the `chat_room_member` model with: last_read_message_id
- Accurate unread message counts
- Read receipts
- Delivery acknowledgements

---

### Smart Notification System

- Introduce a Notification Service consuming message events.
- Send push notifications only when:
- User is offline
- Message priority warrants notification
- Prevent notification spam using rate limiting and batching.

---
