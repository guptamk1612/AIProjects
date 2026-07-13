package com.spai.ollama.repository;

import com.spai.ollama.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {

}
