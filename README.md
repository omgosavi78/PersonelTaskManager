# Personal Task Manager

A full-stack personal task management application built with React frontend and Spring Boot backend, featuring MySQL database integration.

## 🚀 Features

### Frontend (React)
- **Modern UI**: Clean, responsive design with dark/light theme support
- **Task Management**: Create, read, update, delete tasks with full CRUD operations
- **Task Filtering**: Filter by status, priority, deadline, and search functionality
- **Dashboard**: Comprehensive analytics and task statistics
- **Calendar Integration**: Visual task scheduling and deadline tracking
- **Reminders**: Set and manage task reminders
- **Authentication**: Secure user registration and login with JWT tokens
- **Real-time Updates**: Dynamic task status updates and progress tracking

### Backend (Spring Boot)
- **RESTful API**: Complete REST API with comprehensive endpoints
- **JWT Authentication**: Secure token-based authentication
- **Database Integration**: MySQL database with JPA/Hibernate
- **Task Management**: Full CRUD operations with advanced filtering
- **Analytics**: Task statistics and performance metrics
- **Search & Pagination**: Advanced search and pagination support
- **CORS Configuration**: Properly configured for frontend integration
- **Validation**: Comprehensive input validation and error handling

## 🛠️ Technology Stack

### Frontend
- **React 18** - Modern React with hooks
- **Vite** - Fast build tool and dev server
- **Tailwind CSS** - Utility-first CSS framework
- **Lucide React** - Beautiful icons
- **Context API** - State management

### Backend
- **Spring Boot 3.2** - Java framework
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Database operations
- **MySQL 8.0** - Database
- **JWT** - Token-based authentication
- **Maven** - Dependency management

## 📋 Prerequisites

- **Java 17+** - For backend development
- **Node.js 16+** - For frontend development
- **MySQL 8.0+** - Database
- **Maven 3.6+** - Backend build tool
- **Git** - Version control

## 🚀 Quick Start

### Option 1: Automated Setup (Recommended)
```bash
# Run the setup script
setup-project.bat
```

### Option 2: Manual Setup

#### 1. Clone the Repository
```bash
git clone <repository-url>
cd PersonelTaskManager
```

#### 2. Database Setup
```bash
# Start MySQL service
# Run the database setup script
mysql -u root -p < backend/database-setup.sql
```

#### 3. Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
Backend will start on `http://localhost:8080`

#### 4. Frontend Setup
```bash
# In a new terminal
npm install
npm run dev
```
Frontend will start on `http://localhost:5173`

## 📖 API Documentation

### Authentication Endpoints
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login

### Task Endpoints
- `GET /api/tasks` - Get all tasks
- `GET /api/tasks/{id}` - Get task by ID
- `POST /api/tasks` - Create new task
- `PUT /api/tasks/{id}` - Update task
- `DELETE /api/tasks/{id}` - Delete task
- `PATCH /api/tasks/{id}/toggle` - Toggle task status

### Filtering & Search
- `GET /api/tasks/status/{status}` - Filter by status
- `GET /api/tasks/priority/{priority}` - Filter by priority
- `GET /api/tasks/deadline/{date}` - Filter by deadline
- `GET /api/tasks/overdue` - Get overdue tasks
- `GET /api/tasks/reminders` - Get upcoming reminders
- `GET /api/tasks/search?query={query}` - Search tasks

### Analytics
- `GET /api/tasks/stats` - Get task statistics
- `GET /api/tasks/page` - Paginated task list

## 🧪 Testing

### Postman Collection
Import the provided Postman collection for comprehensive API testing:
- File: `backend/Personal-Task-Manager-API.postman_collection.json`
- Guide: `backend/API-TESTING-GUIDE.md`

### Test Credentials
```
Email: john@example.com
Password: password123
```

## 📁 Project Structure

```
PersonelTaskManager/
├── backend/                 # Spring Boot backend
│   ├── src/main/java/      # Java source code
│   ├── src/main/resources/ # Configuration files
│   ├── database-setup.sql  # Database setup script
│   ├── run-backend.bat     # Backend startup script
│   └── pom.xml            # Maven configuration
├── src/                    # React frontend
│   ├── components/        # React components
│   ├── context/          # Context providers
│   ├── services/          # API services
│   └── assets/           # Static assets
├── public/               # Public assets
├── setup-project.bat     # Project setup script
└── README.md            # This file
```

## 🔧 Configuration

### Backend Configuration
Update `backend/src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanager
spring.datasource.username=your_username
spring.datasource.password=your_password

# JWT
jwt.secret=your_secret_key
jwt.expiration=86400000

# CORS
spring.web.cors.allowed-origins=http://localhost:3000,http://localhost:5173
```

### Frontend Configuration
Update `src/services/api.js` if needed:

```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

## 🚀 Deployment

### Backend Deployment
1. Build the JAR file: `mvn clean package`
2. Deploy to your preferred platform (AWS, Heroku, etc.)
3. Update database configuration for production

### Frontend Deployment
1. Build the project: `npm run build`
2. Deploy the `dist` folder to your hosting service
3. Update API base URL for production

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature-name`
3. Commit changes: `git commit -m 'Add feature'`
4. Push to branch: `git push origin feature-name`
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
1. Check the API Testing Guide: `backend/API-TESTING-GUIDE.md`
2. Review the Postman collection for API examples
3. Check the troubleshooting section in the setup guide

## 🎯 Roadmap

- [ ] Email notifications for reminders
- [ ] Task categories and tags
- [ ] File attachments for tasks
- [ ] Team collaboration features
- [ ] Mobile app development
- [ ] Advanced analytics and reporting
- [ ] Integration with external calendars
- [ ] Task templates and recurring tasks

## 🙏 Acknowledgments

- React team for the amazing framework
- Spring Boot team for the robust backend framework
- Tailwind CSS for the utility-first CSS framework
- All open-source contributors

---

**Happy Task Managing! 🎉**