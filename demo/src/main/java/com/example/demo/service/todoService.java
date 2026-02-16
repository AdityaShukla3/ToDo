package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.todoModel;
import com.example.demo.repository.todoRepo;
import com.example.demo.dto.todorequestdto;
import com.example.demo.dto.todoResponsedto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class todoService {
    @Autowired
    private todoRepo todoRepository;

    public todoResponsedto createTodo(String userId, todorequestdto request) {
        todoModel todo = new todoModel();
        todo.setUserId(userId);
        todo.setDescription(request.getDescription());
        todo.setCompleted(false);
        todo.setCreatedAt(LocalDateTime.now());
        todo.setUpdatedAt(LocalDateTime.now());

        todoModel savedTodo = todoRepository.save(todo);
        return convertToDto(savedTodo);
    }

    public List<todoResponsedto> getTodosByUserId(String userId) {
        return todoRepository.findByUserId(userId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public todoResponsedto getTodoById(String todoId) {
        todoModel todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
        return convertToDto(todo);
    }

    public todoResponsedto updateTodo(String todoId, todorequestdto request) {
        todoModel todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todo.setDescription(request.getDescription());
        todo.setUpdatedAt(LocalDateTime.now());

        todoModel updatedTodo = todoRepository.save(todo);
        return convertToDto(updatedTodo);
    }

    public void deleteTodo(String todoId) {
        if (!todoRepository.existsById(todoId)) {
            throw new RuntimeException("Todo not found");
        }
        todoRepository.deleteById(todoId);
    }

    public todoResponsedto toggleTodoCompletion(String todoId) {
        todoModel todo = todoRepository.findById(todoId)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todo.setCompleted(!todo.isCompleted());
        todo.setUpdatedAt(LocalDateTime.now());

        todoModel updatedTodo = todoRepository.save(todo);
        return convertToDto(updatedTodo);
    }

    private todoResponsedto convertToDto(todoModel todo) {
        todoResponsedto dto = new todoResponsedto();
        dto.setId(todo.getId());
        dto.setDescription(todo.getDescription());
        dto.setCompleted(todo.isCompleted());
        dto.setCreatedAt(todo.getCreatedAt());
        dto.setUpdatedAt(todo.getUpdatedAt());
        return dto;
    }
}