package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.model.userModel;
import java.util.Optional;

@Repository
public interface userRepo extends MongoRepository<userModel, String> {
    Optional<userModel> findByUsername(String username);
    Optional<userModel> findByEmail(String email);
}
