# Todo App with Authentication - API Documentation

## Overview
A complete Spring Boot Todo application with JWT authentication and MongoDB integration. Users can register, login, and manage their todos with subtasks.

## Technology Stack
- **Framework**: Spring Boot 4.0.2
- **Database**: MongoDB (mongodb://localhost:27017/todo_app)
- **Security**: JWT (JSON Web Tokens)
- **Build**: Maven
- **Java Version**: 17

## Database Schema

### Users Collection
```json
{
  "_id": ObjectId,
  "username": "string",
  "email": "string",
  "password": "string (hashed with BCrypt)"
}
```

### Todos Collection
```json
{
  "_id": ObjectId,
  "userId": "string (user's _id)",
  "description": "string",
  "completed": "boolean",
  "createdAt": "LocalDateTime",
  "updatedAt": "LocalDateTime",
  "subtasks": [
    {
      "id": "string (UUID)",
      "description": "string",
      "completed": "boolean"
    }
  ]
}
```

## API Endpoints

### Authentication Endpoints

#### 1. Register User
- **POST** `/api/auth/register`
- **Request Body**:
```json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "securePassword123"
}
```
- **Response**:
```json
{
  "token": null,
  "username": "john_doe",
  "message": "User registered successfully"
}
```

#### 2. Login User
- **POST** `/api/auth/login`
- **Request Body**:
```json
{
  "username": "john_doe",
  "password": "securePassword123"
}
```
- **Response**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "username": "john_doe",
  "message": "Login successful"
}
```

### Todo Endpoints
*All endpoints require JWT token in Authorization header: `Authorization: Bearer <token>`*

#### 1. Create Todo
- **POST** `/api/todos`
- **Headers**: `Authorization: Bearer <token>`
- **Request Body**:
```json
{
  "description": "Buy groceries",
  "subtasks": [
    {
      "description": "Buy milk"
    },
    {
      "description": "Buy bread"
    }
  ]
}
```
- **Response**:
```json
{
  "id": "507f1f77bcf86cd799439011",
  "description": "Buy groceries",
  "completed": false,
  "createdAt": "2026-02-16T10:30:00",
  "updatedAt": "2026-02-16T10:30:00",
  "subtasks": [
    {
      "id": "uuid-123",
      "description": "Buy milk",
      "completed": false
    },
    {
      "id": "uuid-456",
      "description": "Buy bread",
      "completed": false
    }
  ]
}
```

#### 2. Get All User Todos
- **GET** `/api/todos`
- **Headers**: `Authorization: Bearer <token>`
- **Response**: Array of todo objects

#### 3. Get Single Todo
- **GET** `/api/todos/{todoId}`
- **Response**: Single todo object

#### 4. Update Todo
- **PUT** `/api/todos/{todoId}`
- **Request Body**:
```json
{
  "description": "Buy groceries and supplies",
  "subtasks": [
    {
      "id": "uuid-123",
      "description": "Buy milk",
      "completed": true
    }
  ]
}
```
- **Response**: Updated todo object

#### 5. Delete Todo
- **DELETE** `/api/todos/{todoId}`
- **Response**:
```json
{
  "token": null,
  "username": null,
  "message": "Todo deleted successfully"
}
```

#### 6. Toggle Todo Completion Status
- **PUT** `/api/todos/{todoId}/toggle`
- **Response**: Updated todo object with flipped `completed` status

#### 7. Toggle Subtask Completion Status
- **PUT** `/api/todos/{todoId}/subtask/{subtaskId}/toggle`
- **Response**: Updated todo object with flipped subtask `completed` status

## Running the Application

### Prerequisites
1. MongoDB must be running on `mongodb://localhost:27017/`
2. Java 17 or higher
3. Maven 3.9.x or higher

### Start MongoDB
```bash
# Windows
mongod.exe --dbpath "C:\data\db"

# Linux/Mac
mongod
```

### Build and Run
```bash
cd demo
mvn clean compile
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Project Structure
```
demo/
├── src/main/java/com/example/demo/
│   ├── controller/
│   │   ├── AuthController.java       (Register, Login endpoints)
│   │   └── todoController.java       (Todo CRUD operations)
│   ├── model/
│   │   ├── userModel.java            (User entity)
│   │   └── todoModel.java            (Todo entity with subtasks)
│   ├── dto/
│   │   ├── RegisterRequestDto.java
│   │   ├── LoginRequestDto.java
│   │   ├── todorequestdto.java
│   │   ├── todoResponsedto.java
│   │   └── tokenResponsedto.java
│   ├── service/
│   │   ├── authService.java          (Authentication logic)
│   │   └── todoService.java          (Todo business logic)
│   ├── repository/
│   │   ├── userRepo.java             (MongoDB operations for users)
│   │   └── todoRepo.java             (MongoDB operations for todos)
│   ├── util/
│   │   └── JwtUtil.java              (JWT token generation/validation)
│   └── DemoApplication.java
├── src/main/resources/
│   └── application.properties        (Configuration)
└── pom.xml                           (Maven configuration)
```

## Key Features

1. **User Authentication**
   - Secure password hashing with BCrypt
   - JWT token-based authentication
   - Token expiration after 24 hours

2. **Todo Management**
   - Create, Read, Update, Delete (CRUD) operations
   - Toggle todo completion status
   - Nested subtasks support
   - Timestamp tracking (createdAt, updatedAt)

3. **Security**
   - Password validation with regex
   - Email validation
   - Authorization checks on protected endpoints
   - CORS enabled for all origins

4. **Data Persistence**
   - MongoDB for scalable document storage
   - Spring Data MongoDB for data access layer
   - Automatic collection creation

## Dependencies
- Spring Boot Starter Data MongoDB
- Spring Boot Starter Web
- Spring Boot Starter Security
- Spring Boot Starter Validation
- JJWT (JSON Web Token) 0.12.3
- Lombok
- Spring Boot Starter Test

## Configuration

**application.properties**:
```properties
spring.application.name=demo
spring.data.mongodb.uri=mongodb://localhost:27017/todo_app
spring.data.mongodb.database=todo_app
server.port=8080

# Optional JWT Configuration
jwt.secret=ThisIsAVeryLongSecretKeyThatIsAtLeast32CharactersLongForHS256Algorithm
jwt.expiration=86400000  # 24 hours in milliseconds
```

## Example Usage Flow

1. **Register a new user**
   ```
   POST /api/auth/register
   {
     "username": "jane_smith",
     "email": "jane@example.com",
     "password": "password123"
   }
   ```

2. **Login to get JWT token**
   ```
   POST /api/auth/login
   {
     "username": "jane_smith",
     "password": "password123"
   }
   ```
   Response includes: `"token": "..."` (save this token)

3. **Create a todo with subtasks**
   ```
   POST /api/todos
   Authorization: Bearer <token>
   {
     "description": "Complete project",
     "subtasks": [
       {"description": "Design database"},
       {"description": "Implement API"},
       {"description": "Write tests"}
     ]
   }
   ```

4. **Get all todos**
   ```
   GET /api/todos
   Authorization: Bearer <token>
   ```

5. **Toggle subtask completion**
   ```
   PUT /api/todos/{todoId}/subtask/{subtaskId}/toggle
   ```

## Error Handling

All endpoints return appropriate HTTP status codes:
- `200 OK` - Successful request
- `400 Bad Request` - Invalid input or logic error
- `401 Unauthorized` - Missing or invalid token
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

Error response format:
```json
{
  "token": null,
  "username": null,
  "message": "Error description"
}
```

## Testing

Run tests with:
```bash
mvn test
```

## Future Enhancements
- Priority levels for todos
- Shared todos with other users
- Recurring todos
- Todo categories/tags
- Notification system
- Rate limiting
- Pagination for todo lists
