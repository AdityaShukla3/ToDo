# Quick Start Guide

## Prerequisites
- Java 17+
- MongoDB running locally
- Maven 3.9+

## Step 1: Start MongoDB
```powershell
# Make sure MongoDB is running on localhost:27017
# If MongoDB is installed, run:
mongod.exe --dbpath "C:\data\db"
```

## Step 2: Build and Run the Application
```powershell
cd d:\DOWNLOADS\todo\demo
mvn clean compile
mvn spring-boot:run
```

Application will start on `http://localhost:8080`

## Step 3: Test the API using cURL or Postman

### Register a User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123"
  }'
```

Response includes a JWT token. Copy it for next steps.

### Create a Todo (Replace TOKEN with actual token)
```bash
curl -X POST http://localhost:8080/api/todos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer TOKEN" \
  -d '{
    "description": "My first todo",
    "subtasks": [
      {"description": "Subtask 1"},
      {"description": "Subtask 2"}
    ]
  }'
```

### Get All Todos
```bash
curl -X GET http://localhost:8080/api/todos \
  -H "Authorization: Bearer TOKEN"
```

### Update Todo (Replace ID with actual todo ID)
```bash
curl -X PUT http://localhost:8080/api/todos/ID \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Updated todo description",
    "subtasks": [
      {
        "id": "subtask-id",
        "description": "Updated subtask",
        "completed": true
      }
    ]
  }'
```

### Toggle Todo Completion
```bash
curl -X PUT http://localhost:8080/api/todos/ID/toggle \
  -H "Authorization: Bearer TOKEN"
```

### Delete Todo
```bash
curl -X DELETE http://localhost:8080/api/todos/ID \
  -H "Authorization: Bearer TOKEN"
```

## Using Postman

1. Import the collection from the requests below
2. Replace `{{TOKEN}}` with actual JWT token from login response
3. Replace `{{TODO_ID}}` and `{{SUBTASK_ID}}` with actual IDs

## Key Endpoints Summary

| Method | Endpoint | Auth Required | Purpose |
|--------|----------|---------------|---------|
| POST | /api/auth/register | No | Register new user |
| POST | /api/auth/login | No | Login and get JWT token |
| POST | /api/todos | Yes | Create new todo |
| GET | /api/todos | Yes | Get all user's todos |
| GET | /api/todos/{id} | No | Get specific todo |
| PUT | /api/todos/{id} | Yes | Update todo |
| DELETE | /api/todos/{id} | Yes | Delete todo |
| PUT | /api/todos/{id}/toggle | Yes | Toggle todo completion |
| PUT | /api/todos/{id}/subtask/{sid}/toggle | Yes | Toggle subtask completion |

## Troubleshooting

### MongoDB Connection Error
- Ensure MongoDB is running on `localhost:27017`
- Check if port 27017 is accessible
- Verify MongoDB URI in `application.properties`

### JWT Token Expired
- Get a new token by logging in again
- Default expiration is 24 hours

### Port 8080 Already in Use
- Change port in `application.properties`:
  ```properties
  server.port=8081
  ```

### Compilation Errors
```bash
mvn clean
mvn compile
```

## Project Files Reference

- **Models**: `src/main/java/com/example/demo/model/`
- **Controllers**: `src/main/java/com/example/demo/controller/`
- **Services**: `src/main/java/com/example/demo/service/`
- **Repositories**: `src/main/java/com/example/demo/repository/`
- **DTOs**: `src/main/java/com/example/demo/dto/`
- **Configuration**: `src/main/resources/application.properties`

## Next Steps

1. Read [API_DOCUMENTATION.md](API_DOCUMENTATION.md) for complete API reference
2. Explore the code structure
3. Add more features like priorities, categories, or sharing
4. Deploy to production with proper security configurations
