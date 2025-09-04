import { createContext, useContext, useReducer } from 'react';

const AppContext = createContext();

// Initial state with dummy data
const initialState = {
  currentPage: 'dashboard',
  tasks: [
    {
      id: 1,
      title: 'Complete project proposal',
      description: 'Write and submit the quarterly project proposal for Q1 2024',
      priority: 'high',
      deadline: '2024-01-15',
      status: 'in-progress',
      progress: 65,
      subtasks: [
        { id: 1, title: 'Research market trends', completed: true },
        { id: 2, title: 'Draft initial proposal', completed: true },
        { id: 3, title: 'Review with team', completed: false },
        { id: 4, title: 'Finalize and submit', completed: false }
      ],
      reminder: '2024-01-14T09:00:00',
      createdAt: '2024-01-10T10:00:00'
    },
    {
      id: 2,
      title: 'Update website content',
      description: 'Refresh the homepage and about page content',
      priority: 'medium',
      deadline: '2024-01-20',
      status: 'pending',
      progress: 30,
      subtasks: [
        { id: 1, title: 'Review current content', completed: true },
        { id: 2, title: 'Write new copy', completed: false },
        { id: 3, title: 'Update images', completed: false }
      ],
      reminder: null,
      createdAt: '2024-01-12T14:30:00'
    },
    {
      id: 3,
      title: 'Team meeting preparation',
      description: 'Prepare agenda and materials for weekly team meeting',
      priority: 'low',
      deadline: '2024-01-18',
      status: 'completed',
      progress: 100,
      subtasks: [
        { id: 1, title: 'Create agenda', completed: true },
        { id: 2, title: 'Prepare presentation slides', completed: true },
        { id: 3, title: 'Send meeting invites', completed: true }
      ],
      reminder: '2024-01-17T15:00:00',
      createdAt: '2024-01-15T09:15:00'
    },
    {
      id: 4,
      title: 'Client presentation',
      description: 'Prepare and deliver presentation to new client',
      priority: 'high',
      deadline: '2024-01-25',
      status: 'pending',
      progress: 0,
      subtasks: [
        { id: 1, title: 'Research client background', completed: false },
        { id: 2, title: 'Create presentation deck', completed: false },
        { id: 3, title: 'Practice presentation', completed: false },
        { id: 4, title: 'Schedule meeting', completed: false }
      ],
      reminder: '2024-01-24T10:00:00',
      createdAt: '2024-01-16T11:20:00'
    }
  ],
  user: {
    name: 'John Doe',
    email: 'john.doe@example.com',
    avatar: null
  },
  analytics: {
    dailyCompleted: [
      { date: '2024-01-10', completed: 3 },
      { date: '2024-01-11', completed: 2 },
      { date: '2024-01-12', completed: 4 },
      { date: '2024-01-13', completed: 1 },
      { date: '2024-01-14', completed: 5 },
      { date: '2024-01-15', completed: 2 },
      { date: '2024-01-16', completed: 3 }
    ],
    weeklyCompleted: [
      { week: 'Week 1', completed: 15 },
      { week: 'Week 2', completed: 18 },
      { week: 'Week 3', completed: 12 },
      { week: 'Week 4', completed: 20 }
    ],
    performanceScore: 85
  }
};

// Reducer for state management
const appReducer = (state, action) => {
  switch (action.type) {
    case 'SET_CURRENT_PAGE':
      return { ...state, currentPage: action.payload };
    
    case 'ADD_TASK':
      return {
        ...state,
        tasks: [...state.tasks, { ...action.payload, id: Date.now() }]
      };
    
    case 'UPDATE_TASK':
      return {
        ...state,
        tasks: state.tasks.map(task =>
          task.id === action.payload.id ? { ...task, ...action.payload } : task
        )
      };
    
    case 'DELETE_TASK':
      return {
        ...state,
        tasks: state.tasks.filter(task => task.id !== action.payload)
      };
    
    case 'TOGGLE_TASK_STATUS':
      return {
        ...state,
        tasks: state.tasks.map(task =>
          task.id === action.payload
            ? { 
                ...task, 
                status: task.status === 'completed' ? 'pending' : 'completed',
                progress: task.status === 'completed' ? task.progress : 100
              }
            : task
        )
      };
    
    case 'UPDATE_TASK_PROGRESS':
      return {
        ...state,
        tasks: state.tasks.map(task =>
          task.id === action.payload.id
            ? { ...task, progress: action.payload.progress }
            : task
        )
      };
    
    default:
      return state;
  }
};

export const AppProvider = ({ children }) => {
  const [state, dispatch] = useReducer(appReducer, initialState);

  const value = {
    ...state,
    dispatch
  };

  return (
    <AppContext.Provider value={value}>
      {children}
    </AppContext.Provider>
  );
};

export const useApp = () => {
  const context = useContext(AppContext);
  if (!context) {
    throw new Error('useApp must be used within an AppProvider');
  }
  return context;
};
