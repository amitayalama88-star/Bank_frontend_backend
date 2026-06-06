import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import './App.css';
import Login from './components/Login';
import Signup from './components/Signup';
import Dashboard from './components/Dashboard';

function App() {
  const token = localStorage.getItem('token');

  return (
    <Router>
      <div className="App">
        <nav className="navbar">
          <Link to="/" className="navbar-brand">DemoBank</Link>
          <div className="navbar-links">
            {!token ? (
              <>
                <Link to="/login">Login</Link>
                <Link to="/signup">Open Account</Link>
              </>
            ) : (
              <Link to="/dashboard">Dashboard</Link>
            )}
          </div>
        </nav>
        
        <div className="container">
          <Routes>
            <Route path="/" element={
              <div className="hero-panel">
                <p className="eyebrow">Demo credentials: admin@demobank / admin@123</p>
                <h1>DemoBank Operations</h1>
                <p>Log in as an admin or seeded customer to manage accounts, balances, refunds, and transaction history.</p>
                <div className="hero-actions">
                  <Link to="/login" className="btn btn-primary">Login</Link>
                  <Link to="/signup" className="btn btn-secondary">Open Account</Link>
                </div>
              </div>
            } />
            <Route path="/login" element={<Login />} />
            <Route path="/signup" element={<Signup />} />
            <Route path="/dashboard" element={<Dashboard />} />
          </Routes>
        </div>
      </div>
    </Router>
  );
}

export default App;
