# Personal Task Manager - Backend API

A Spring Boot REST API for the Personal Task Manager application with MySQL database integration.

## Features

- **User Authentication**: JWT-based authentication with registration and login
- **Task Management**: CRUD operations for tasks with user isolation
- **Subtask Support**: Nested subtasks with progress tracking
- **Priority & Status**: Task prioritization and status management
- **Reminders**: Task reminder functionality
- **MySQL Integration**: Persistent data storage with JPA/Hibernate

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** with JWT
- **Spring Data JPA** with Hibernate
- **MySQL 8.0**
- **Maven** for dependency management

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0 or higher

## Database Setup

1. **Install MySQL** and start the service
2. **Create database**:
   ```sql
   CREATE DATABASE taskmanager;
   ```
3. **Update credentials** in `application.properties`:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

## Running the Application

1. **Navigate to backend directory**:
   ```bash
   cd backend
   ```

2. **Install dependencies**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

The API will be available at `http://localhost:8080`

## API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login

### Tasks
- `GET /api/tasks` - Get all user tasks
- `POST /api/tasks` - Create new task
- `PUT /api/tasks/{id}` - Update task
- `DELETE /api/tasks/{id}` - Delete task
- `PATCH /api/tasks/{id}/toggle` - Toggle task status
- `GET /api/tasks/stats` - Get task statistics
- `GET /api/tasks/status/{status}` - Get tasks by status
- `GET /api/tasks/priority/{priority}` - Get tasks by priority
- `GET /api/tasks/deadline/{date}` - Get tasks by deadline
- `GET /api/tasks/overdue` - Get overdue tasks
- `GET /api/tasks/reminders` - Get upcoming reminders

## Database Schema

### Users Table
- `id` (Primary Key)
- `name` (VARCHAR)
- `email` (VARCHAR, Unique)
- `password` (VARCHAR, Encrypted)
- `avatar_url` (VARCHAR, Optional)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

### Tasks Table
- `id` (Primary Key)
- `title` (VARCHAR)
- `description` (TEXT)
- `priority` (ENUM: LOW, MEDIUM, HIGH)
- `status` (ENUM: PENDING, IN_PROGRESS, COMPLETED)
- `deadline` (DATE)
- `progress_percentage` (INTEGER)
- `reminder_time` (TIMESTAMP, Optional)
- `user_id` (Foreign Key)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

### Subtasks Table
- `id` (Primary Key)
- `title` (VARCHAR)
- `is_completed` (BOOLEAN)
- `task_id` (Foreign Key)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

## Security

- **JWT Authentication**: Secure token-based authentication
- **Password Encryption**: BCrypt password hashing
- **CORS Configuration**: Cross-origin resource sharing enabled
- **User Isolation**: Users can only access their own tasks

## Configuration

Key configuration properties in `application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanager
spring.datasource.username=root
spring.datasource.password=password

# JWT
jwt.secret=mySecretKey
jwt.expiration=86400000

# CORS
spring.web.cors.allowed-origins=http://localhost:3000,http://localhost:5173,http://localhost:5174
```

## Development

### Project Structure
```
src/main/java/com/taskmanager/personal/
├── config/          # Configuration classes
├── controller/      # REST controllers
├── dto/            # Data Transfer Objects
├── entity/         # JPA entities
├── repository/     # Data access layer
├── security/       # Security components
├── service/        # Business logic
└── util/          # Utility classes
```

### Building for Production
```bash
mvn clean package
java -jar target/personal-task-manager-1.0.0.jar
```

## Testing

Run tests with:
```bash
mvn test
```

## Frontend Integration

The backend is designed to work with the React frontend. Make sure to:

1. Start the backend server on port 8080
2. Configure the frontend to use `http://localhost:8080` as the API base URL
3. Include JWT token in Authorization header for authenticated requests

## Troubleshooting

### Common Issues

1. **Database Connection Error**: Verify MySQL is running and credentials are correct
2. **Port Already in Use**: Change `server.port` in application.properties
3. **CORS Issues**: Check allowed origins in SecurityConfig
4. **JWT Token Issues**: Verify secret key and expiration settings

### Logs

Enable debug logging by setting:
```properties
logging.level.com.taskmanager.personal=DEBUG
```
