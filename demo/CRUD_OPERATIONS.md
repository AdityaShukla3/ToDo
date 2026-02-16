# Basic CRUD Operations - Todo App

## Authentication (No Validation)
- **Register**: `POST /api/auth/register` - Create new user
- **Login**: `POST /api/auth/login` - Get JWT token

## Todo CRUD Operations

### CREATE
**Endpoint**: `POST /api/todos`
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN" \
  -d '{
    "description": "Buy groceries",
    "subtasks": [
      {"description": "Buy milk"},
      {"description": "Buy bread"}
    ]
  }'
```
**Returns**: Created todo with ID

---

### READ - Get All Todos
**Endpoint**: `GET /api/todos`
```bash
curl -X GET http://localhost:8080/api/todos \
  -H "Authorization: Bearer TOKEN"
```
**Returns**: Array of all user's todos

---

### READ - Get Single Todo
**Endpoint**: `GET /api/todos/{todoId}`
```bash
curl -X GET http://localhost:8080/api/todos/507f1f77bcf86cd799439011
```
**Returns**: Single todo object

---

### UPDATE
**Endpoint**: `PUT /api/todos/{todoId}`
```bash
curl -X PUT http://localhost:8080/api/todos/507f1f77bcf86cd799439011 \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Updated description",
    "subtasks": [
      {
        "id": "uuid-123",
        "description": "Updated subtask",
        "completed": true
      }
    ]
  }'
```
**Returns**: Updated todo object

---

### DELETE
**Endpoint**: `DELETE /api/todos/{todoId}`
```bash
curl -X DELETE http://localhost:8080/api/todos/507f1f77bcf86cd799439011 \
  -H "Authorization: Bearer TOKEN"
```
**Returns**: Success message

---

## Additional Operations

### Toggle Todo Completion
**Endpoint**: `PUT /api/todos/{todoId}/toggle`
```bash
curl -X PUT http://localhost:8080/api/todos/507f1f77bcf86cd799439011/toggle \
  -H "Authorization: Bearer TOKEN"
```

### Toggle Subtask Completion
**Endpoint**: `PUT /api/todos/{todoId}/subtask/{subtaskId}/toggle`
```bash
curl -X PUT http://localhost:8080/api/todos/507f1f77bcf86cd799439011/subtask/uuid-123/toggle \
  -H "Authorization: Bearer TOKEN"
```

---

## Service Layer Methods

**TodoService** includes:
```java
- createTodo(userId, request)          // Create new todo
- getTodosByUserId(userId)             // Get all user's todos
- getTodoById(todoId)                  // Get specific todo
- updateTodo(todoId, request)          // Update todo
- deleteTodo(todoId)                   // Delete todo
- toggleTodoCompletion(todoId)         // Toggle todo status
- toggleSubtaskCompletion(todoId, subtaskId)  // Toggle subtask status
```

---

## Repository Methods

**TodoRepo** (MongoDB):
```java
- save(todo)                           // Create/Update
- findById(todoId)                     // Read
- findByUserId(userId)                 // Read all user todos
- deleteById(todoId)                   // Delete
- existsById(todoId)                   // Check existence
```

**UserRepo** (MongoDB):
```java
- save(user)                           // Create/Update
- findById(userId)                     // Read
- findByUsername(username)             // Find by username
- findByEmail(email)                   // Find by email
```

---

## Features

✅ No Jakarta Validation
✅ Minimal, clean code
✅ Basic CRUD operations for todos
✅ JWT-based authentication
✅ Subtasks support
✅ Completion status tracking
✅ User-specific todos
✅ MongoDB persistence
