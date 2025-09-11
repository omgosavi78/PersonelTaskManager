# Personal Task Manager - Backend API Testing Guide

## Overview
This guide provides comprehensive instructions for setting up, running, and testing the Personal Task Manager backend API.

## Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher
- Postman (for API testing)

## Database Setup

### 1. Install MySQL
Make sure MySQL is installed and running on your system.

### 2. Create Database
Run the SQL script to create the database and sample data:

```bash
mysql -u root -p < database-setup.sql
```

Or manually execute the SQL commands in `database-setup.sql`.

### 3. Update Database Configuration
Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanager?useSSL=false&serverTimezone=UTC&createDatabaseIfNotExist=true
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Running the Application

### 1. Build the Project
```bash
mvn clean install
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Testing with Postman

### 1. Import Collection
1. Open Postman
2. Click "Import" button
3. Select the `Personal-Task-Manager-API.postman_collection.json` file
4. The collection will be imported with all endpoints

### 2. Set Environment Variables
1. Create a new environment in Postman
2. Add the following variables:
   - `base_url`: `http://localhost:8080`
   - `token`: (leave empty, will be set after login)

### 3. Testing Workflow

#### Step 1: Register a New User
1. Use the "Register User" request
2. Update the request body with your details:
```json
{
  "name": "Your Name",
  "email": "your.email@example.com",
  "password": "yourpassword123"
}
```
3. Send the request
4. Copy the `token` from the response
5. Set the `token` variable in your Postman environment

#### Step 2: Login (Alternative to Registration)
1. Use the "Login User" request
2. Update the request body:
```json
{
  "email": "your.email@example.com",
  "password": "yourpassword123"
}
```
3. Send the request
4. Copy the `token` from the response
5. Set the `token` variable in your Postman environment

#### Step 3: Test Task Operations
1. **Create Task**: Use the "Create Task" request
2. **Get All Tasks**: Use the "Get All Tasks" request
3. **Get Task by ID**: Use the "Get Task by ID" request (update the ID in the URL)
4. **Update Task**: Use the "Update Task" request
5. **Toggle Task Status**: Use the "Toggle Task Status" request
6. **Delete Task**: Use the "Delete Task" request

#### Step 4: Test Filtering and Search
1. **Get Tasks by Status**: Test with "pending", "in-progress", "completed"
2. **Get Tasks by Priority**: Test with "low", "medium", "high"
3. **Get Tasks by Deadline**: Test with specific dates
4. **Get Overdue Tasks**: Check for tasks past their deadline
5. **Get Upcoming Reminders**: Check for tasks with upcoming reminders
6. **Search Tasks**: Test search functionality with keywords

#### Step 5: Test Analytics
1. **Get Task Statistics**: View comprehensive task statistics
2. **Get Tasks with Pagination**: Test pagination with different parameters

## API Endpoints Reference

### Authentication Endpoints
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login user

### Task Endpoints
- `GET /api/tasks` - Get all tasks for authenticated user
- `GET /api/tasks/{id}` - Get task by ID
- `POST /api/tasks` - Create new task
- `PUT /api/tasks/{id}` - Update task
- `DELETE /api/tasks/{id}` - Delete task
- `PATCH /api/tasks/{id}/toggle` - Toggle task status

### Filtering Endpoints
- `GET /api/tasks/status/{status}` - Get tasks by status
- `GET /api/tasks/priority/{priority}` - Get tasks by priority
- `GET /api/tasks/deadline/{date}` - Get tasks by deadline
- `GET /api/tasks/overdue` - Get overdue tasks
- `GET /api/tasks/reminders` - Get upcoming reminders
- `GET /api/tasks/search?query={query}` - Search tasks

### Analytics Endpoints
- `GET /api/tasks/stats` - Get task statistics
- `GET /api/tasks/page?page={page}&size={size}&sortBy={field}&sortDir={direction}` - Get tasks with pagination

## Request/Response Examples

### Create Task Request
```json
{
  "title": "Complete Project Proposal",
  "description": "Write and submit the project proposal for Q1",
  "priority": "high",
  "status": "pending",
  "deadline": "2024-02-15",
  "reminderTime": "2024-02-14T09:00:00"
}
```

### Task Response
```json
{
  "id": 1,
  "title": "Complete Project Proposal",
  "description": "Write and submit the project proposal for Q1",
  "priority": "high",
  "status": "pending",
  "deadline": "2024-02-15",
  "progressPercentage": 0,
  "reminderTime": "2024-02-14T09:00:00",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00",
  "userId": 1,
  "subtasks": []
}
```

### Task Statistics Response
```json
{
  "totalTasks": 10,
  "pendingTasks": 5,
  "inProgressTasks": 3,
  "completedTasks": 2,
  "highPriorityTasks": 4,
  "mediumPriorityTasks": 4,
  "lowPriorityTasks": 2,
  "overdueTasks": 1,
  "completionRate": 20.0
}
```

## Error Handling

The API returns appropriate HTTP status codes:
- `200 OK` - Successful request
- `201 Created` - Resource created successfully
- `204 No Content` - Successful deletion
- `400 Bad Request` - Invalid request data
- `401 Unauthorized` - Authentication required
- `403 Forbidden` - Access denied
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error

## Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Check MySQL is running
   - Verify database credentials in `application.properties`
   - Ensure database exists

2. **Authentication Error**
   - Make sure to include `Authorization: Bearer {token}` header
   - Verify token is valid and not expired
   - Check if user exists in database

3. **CORS Error**
   - CORS is configured to allow all origins
   - Check if frontend URL is included in allowed origins

4. **Validation Error**
   - Check request body format
   - Ensure required fields are provided
   - Verify data types match expected format

### Logs
Check application logs for detailed error information:
```bash
tail -f logs/application.log
```

## Performance Testing

For performance testing, you can:
1. Create multiple tasks to test pagination
2. Test search functionality with various queries
3. Test filtering with large datasets
4. Monitor response times for different operations

## Security Testing

Test security features:
1. Try accessing protected endpoints without token
2. Test with invalid tokens
3. Verify user isolation (users can only see their own tasks)
4. Test input validation and sanitization

## Next Steps

After successful API testing:
1. Integrate with React frontend
2. Deploy to production environment
3. Set up monitoring and logging
4. Implement additional features as needed
