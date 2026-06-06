import React, { useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';

const Login = () => {
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');
    const [error, setError] = useState('');

    const loginWithFallback = async (payload) => {
        try {
            return await axios.post('http://localhost:8080/auth/login', payload);
        } catch (gatewayError) {
            return axios.post('http://localhost:8081/auth/login', payload);
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');
        try {
            const response = await loginWithFallback({
                username,
                password
            });
            localStorage.setItem('token', response.data.token);
            localStorage.setItem('userId', response.data.userId);
            localStorage.setItem('username', response.data.username);
            localStorage.setItem('role', response.data.role);
            window.location.href = '/dashboard'; // Force refresh to update navbar
        } catch (err) {
            setError('Invalid username or password');
        }
    };

    return (
        <div className="card auth-form">
            <h2>Welcome Back</h2>
            {error && <div className="alert alert-error">{error}</div>}
            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Username</label>
                    <input
                        type="text"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                        placeholder="a@demobank"
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Password</label>
                    <input
                        type="password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        placeholder="••••••••"
                        required
                    />
                </div>
                <button type="submit" className="btn btn-primary">Login to My Account</button>
            </form>
            <p style={{textAlign: 'center', marginTop: '1rem'}}>
                New to DemoBank? <Link to="/signup">Open an account</Link>
            </p>
        </div>
    );
};

export default Login;
