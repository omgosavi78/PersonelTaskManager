import { useApp } from '../../context/AppContext';
import { Bell, Search, Sun, Moon } from 'lucide-react';

const Header = () => {
  const { currentPage, theme, toggleTheme } = useApp();

  const getPageTitle = () => {
    const titles = {
      dashboard: 'Dashboard',
      tasks: 'Tasks',
      calendar: 'Calendar',
      reminders: 'Reminders',
    };
    return titles[currentPage] || 'Dashboard';
  };

  return (
    <header className="bg-white dark:bg-gray-800 shadow-sm border-b border-gray-200 dark:border-gray-700 px-6 py-4 transition-colors">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-2xl font-semibold text-gray-900 dark:text-gray-100">{getPageTitle()}</h1>
          <p className="text-sm text-gray-500 dark:text-gray-400 mt-1">
            {currentPage === 'dashboard' && 'Overview of your tasks and productivity'}
            {currentPage === 'tasks' && 'Manage your tasks and track progress'}
            {currentPage === 'calendar' && 'View tasks in calendar format'}
            {currentPage === 'reminders' && 'Upcoming reminders and notifications'}
          </p>
        </div>
        
        <div className="flex items-center space-x-4">
          {/* Search */}
          <div className="relative">
            <Search className="w-5 h-5 absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400" />
            <input
              type="text"
              placeholder="Search tasks..."
              className="pl-10 pr-4 py-2 border border-gray-300 dark:border-gray-600 bg-white dark:bg-gray-700 text-gray-900 dark:text-gray-100 rounded-lg focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-transparent w-64 transition-colors"
            />
          </div>

          {/* Notifications */}
          <button className="relative p-2 text-gray-400 hover:text-gray-600 dark:hover:text-gray-200 hover:bg-gray-100 dark:hover:bg-gray-700 rounded-lg transition-colors duration-200">
            <Bell className="w-5 h-5" />
            <span className="absolute -top-1 -right-1 w-3 h-3 bg-red-500 rounded-full"></span>
          </button>

          {/* Theme Toggle */}
          <button
            onClick={toggleTheme}
            aria-label="Toggle theme"
            className="relative w-10 h-10 flex items-center justify-center rounded-full bg-gray-100 dark:bg-gray-700 text-yellow-500 dark:text-blue-300 transition-colors duration-300"
          >
            <span className="absolute inset-0 rounded-full transition-opacity duration-300 ease-out opacity-100 dark:opacity-0 flex items-center justify-center">
              <Sun className="w-5 h-5 transform transition-transform duration-300 ease-out scale-100 dark:scale-0" />
            </span>
            <span className="absolute inset-0 rounded-full transition-opacity duration-300 ease-out opacity-0 dark:opacity-100 flex items-center justify-center">
              <Moon className="w-5 h-5 transform transition-transform duration-300 ease-out scale-0 dark:scale-100" />
            </span>
          </button>
        </div>
      </div>
    </header>
  );
};

export default Header;
