# Personal Task Manager

A modern, desktop-optimized React-based task management application built with Tailwind CSS.

## Features

### 🏠 Dashboard
- **Summary Cards**: Total tasks, completed tasks, pending tasks, and overdue tasks
- **Priority Overview**: Task distribution by priority (high, medium, low)
- **Productivity Charts**: Daily and weekly task completion trends
- **Performance Score**: Overall productivity metrics based on completion rates
- **Quick Stats**: Upcoming deadlines and in-progress tasks

### 📋 Tasks Management
- **Task Cards**: Visual task display with priority indicators and progress bars
- **Task Creation/Editing**: Comprehensive modal with all task details
- **Subtasks**: Dynamic subtask management with completion tracking
- **Priority System**: Color-coded priority levels (red, orange, green)
- **Progress Tracking**: Visual progress bars based on subtask completion
- **Search & Filter**: Advanced filtering by status, priority, and search terms
- **Sorting**: Sort by deadline, priority, or title

### 📅 Calendar View
- **Monthly Calendar**: Visual calendar with task indicators
- **Date Selection**: Click dates to view and manage tasks
- **Task Integration**: Direct task creation and editing from calendar
- **Visual Indicators**: Color-coded task priority indicators on dates
- **Task Counts**: Display task counts per date

### 🔔 Reminders
- **Upcoming Reminders**: Next 7 days of task reminders
- **Overdue Alerts**: Visual indicators for overdue tasks
- **Completed History**: Track completed task reminders
- **Smart Categorization**: Automatic sorting by reminder status

### ⚙️ Settings
- **Profile Management**: User information and avatar
- **Security**: Password change and two-factor authentication
- **Notifications**: Email, push, and reminder preferences
- **Preferences**: Theme, language, and data management

## Tech Stack

- **Frontend**: React 19.1.1
- **Styling**: Tailwind CSS
- **Icons**: Lucide React
- **Charts**: Recharts
- **State Management**: React Context API
- **Build Tool**: Vite

## Getting Started

### Prerequisites
- Node.js (v16 or higher)
- npm or yarn

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd PersonelTaskManager
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

4. Open your browser and navigate to `http://localhost:5173`

### Building for Production

```bash
npm run build
```

The built files will be in the `dist` directory.

## Project Structure

```
src/
├── components/
│   ├── Dashboard/
│   │   ├── Dashboard.jsx
│   │   ├── SummaryCard.jsx
│   │   ├── ProductivityChart.jsx
│   │   └── PerformanceScore.jsx
│   ├── Tasks/
│   │   ├── Tasks.jsx
│   │   ├── TaskCard.jsx
│   │   └── TaskModal.jsx
│   ├── Calendar/
│   │   └── Calendar.jsx
│   ├── Reminders/
│   │   └── Reminders.jsx
│   ├── Settings/
│   │   └── Settings.jsx
│   └── Layout/
│       ├── Sidebar.jsx
│       └── Header.jsx
├── context/
│   └── AppContext.jsx
├── App.jsx
├── main.jsx
└── index.css
```

## Key Features

### Responsive Design
- Optimized for desktop use
- Clean, modern interface
- Intuitive navigation

### Task Management
- Create, edit, and delete tasks
- Subtask management with progress tracking
- Priority-based organization
- Deadline management with overdue detection

### Data Persistence
- Context-based state management
- Dummy data for demonstration
- Ready for backend integration

### User Experience
- Intuitive sidebar navigation
- Visual feedback for all actions
- Consistent design language
- Accessibility considerations

## Future Enhancements

- Backend integration with Spring Boot
- MySQL database connectivity
- User authentication
- Real-time notifications
- Data export/import
- Team collaboration features
- Mobile responsiveness

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is licensed under the MIT License.