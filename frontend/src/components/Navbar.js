import React from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { WiDaySunny } from 'react-icons/wi';
import { FiUser, FiLogOut, FiLogIn } from 'react-icons/fi';
import './Navbar.css';

export default function Navbar() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <Link to="/" className="navbar-brand">
        <WiDaySunny size={32} />
        <span>WeatherPulse</span>
      </Link>

      <div className="navbar-links">
        <Link to="/">Dashboard</Link>
        <Link to="/forecast">Forecast</Link>
        {user && <Link to="/profile">Profile</Link>}
      </div>

      <div className="navbar-actions">
        {user ? (
          <>
            <span className="navbar-user">
              <FiUser size={16} />
              {user.username}
            </span>
            <button className="btn-icon" onClick={handleLogout} title="Logout">
              <FiLogOut size={18} />
            </button>
          </>
        ) : (
          <>
            <Link to="/login" className="btn-ghost">
              <FiLogIn size={16} /> Login
            </Link>
            <Link to="/register" className="btn-primary">Register</Link>
          </>
        )}
      </div>
    </nav>
  );
}
