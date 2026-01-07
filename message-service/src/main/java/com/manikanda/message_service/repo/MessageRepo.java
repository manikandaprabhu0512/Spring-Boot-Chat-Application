package com.manikanda.message_service.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.manikanda.message_service.model.Message;

@Repository
public interface MessageRepo extends MongoRepository<Message, String>{

}
