package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.todorequestdto;
import com.example.demo.dto.todoResponsedto;
import com.example.demo.dto.tokenResponsedto;
import com.example.demo.service.todoService;
import com.example.demo.util.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*", maxAge = 3600)
public class todoController {
    @Autowired
    private todoService todoServiceImpl;

    @Autowired
    private JwtUtil jwtUtil;

    private String extractUserIdFromToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            return jwtUtil.getUsernameFromToken(token);
        }
        throw new RuntimeException("Authorization header missing or invalid");
    }

    @PostMapping
    public ResponseEntity<?> createTodo(@RequestBody todorequestdto request, HttpServletRequest httpRequest) {
        try {
            String userId = extractUserIdFromToken(httpRequest);
            todoResponsedto todo = todoServiceImpl.createTodo(userId, request);
            return ResponseEntity.ok(todo);
        } catch (Exception e) {
            tokenResponsedto errorResponse = new tokenResponsedto();
            errorResponse.setMessage(e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping
    public ResponseEntity<?> getTodos(HttpServletRequest httpRequest) {
        try {
            String userId = extractUserIdFromToken(httpRequest);
            List<todoResponsedto> todos = todoServiceImpl.getTodosByUserId(userId);
            return ResponseEntity.ok(todos);
        } catch (Exception e) {
            tokenResponsedto errorResponse = new tokenResponsedto();
            errorResponse.setMessage(e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping("/{todoId}")
    public ResponseEntity<?> getTodoById(@PathVariable String todoId) {
        try {
            todoResponsedto todo = todoServiceImpl.getTodoById(todoId);
            return ResponseEntity.ok(todo);
        } catch (Exception e) {
            tokenResponsedto errorResponse = new tokenResponsedto();
            errorResponse.setMessage(e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @PutMapping("/{todoId}")
    public ResponseEntity<?> updateTodo(@PathVariable String todoId, @RequestBody todorequestdto request) {
        try {
            todoResponsedto updatedTodo = todoServiceImpl.updateTodo(todoId, request);
            return ResponseEntity.ok(updatedTodo);
        } catch (Exception e) {
            tokenResponsedto errorResponse = new tokenResponsedto();
            errorResponse.setMessage(e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @DeleteMapping("/{todoId}")
    public ResponseEntity<?> deleteTodo(@PathVariable String todoId) {
        try {
            todoServiceImpl.deleteTodo(todoId);
            tokenResponsedto response = new tokenResponsedto();
            response.setMessage("Todo deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            tokenResponsedto errorResponse = new tokenResponsedto();
            errorResponse.setMessage(e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @PutMapping("/{todoId}/toggle")
    public ResponseEntity<?> toggleTodoCompletion(@PathVariable String todoId) {
        try {
            todoResponsedto updatedTodo = todoServiceImpl.toggleTodoCompletion(todoId);
            return ResponseEntity.ok(updatedTodo);
        } catch (Exception e) {
            tokenResponsedto errorResponse = new tokenResponsedto();
            errorResponse.setMessage(e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}