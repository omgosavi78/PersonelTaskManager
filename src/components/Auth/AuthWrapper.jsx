import { useState, useEffect } from 'react';
import Login from './Login';
import Signup from './Signup';
import ResetPassword from './ResetPassword';
import Notification from '../UI/Notification';
import { useAuth } from '../../context/AuthContext';

const AuthWrapper = () => {
  const [authMode, setAuthMode] = useState('login'); // 'login', 'signup', 'reset'
  const { error, successMessage, clearMessages } = useAuth();

  const handleSwitchToSignup = () => {
    clearMessages();
    setAuthMode('signup');
  };

  const handleSwitchToLogin = () => {
    clearMessages();
    setAuthMode('login');
  };

  const handleSwitchToReset = () => {
    clearMessages();
    setAuthMode('reset');
  };

  // Auto-redirect to login after successful signup
  useEffect(() => {
    if (successMessage && successMessage.includes('Account created successfully') && authMode === 'signup') {
      const timer = setTimeout(() => {
        handleSwitchToLogin();
      }, 2000);
      
      return () => clearTimeout(timer);
    }
  }, [successMessage, authMode]);

  const renderAuthComponent = () => {
    switch (authMode) {
      case 'login':
        return (
          <Login
            onSwitchToSignup={handleSwitchToSignup}
            onSwitchToReset={handleSwitchToReset}
          />
        );
      case 'signup':
        return <Signup onSwitchToLogin={handleSwitchToLogin} />;
      case 'reset':
        return <ResetPassword onSwitchToLogin={handleSwitchToLogin} />;
      default:
        return (
          <Login
            onSwitchToSignup={handleSwitchToSignup}
            onSwitchToReset={handleSwitchToReset}
          />
        );
    }
  };

  return (
    <>
      {renderAuthComponent()}
      
      {/* Success Notification */}
      {successMessage && (
        <Notification
          message={successMessage}
          type="success"
          onClose={clearMessages}
        />
      )}
      
      {/* Error Notification */}
      {error && (
        <Notification
          message={error}
          type="error"
          onClose={clearMessages}
        />
      )}
    </>
  );
};

export default AuthWrapper;
