package com.example.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.model.todoModel;
import java.util.List;

@Repository
public interface todoRepo extends MongoRepository<todoModel, String> {
    List<todoModel> findByUserId(String userId);
}
