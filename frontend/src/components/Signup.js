import React, { useState } from 'react';
import axios from 'axios';
import { useNavigate, Link } from 'react-router-dom';

const Signup = () => {
    const [formData, setFormData] = useState({
        username: '',
        password: '',
        email: ''
    });
    const [error, setError] = useState('');
    const [success, setSuccess] = useState('');
    const navigate = useNavigate();

    const registerWithFallback = async (payload) => {
        try {
            return await axios.post('http://localhost:8080/auth/register', payload);
        } catch (gatewayError) {
            return axios.post('http://localhost:8081/auth/register', payload);
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError('');
        setSuccess('');
        try {
            const response = await registerWithFallback(formData);
            await axios.post('http://localhost:8080/accounts', {
                userId: response.data.userId,
                username: response.data.username,
                type: 'SAVINGS'
            });
            localStorage.setItem('token', response.data.token);
            localStorage.setItem('userId', response.data.userId);
            localStorage.setItem('username', response.data.username);
            localStorage.setItem('role', response.data.role);
            setSuccess('Account opened successfully.');
            navigate('/dashboard');
        } catch (err) {
            setError('Registration failed. Username or email might be taken.');
        }
    };

    return (
        <div className="card auth-form">
            <h2>Join DemoBank</h2>
            {error && <div className="alert alert-error">{error}</div>}
            {success && <div className="alert alert-success">{success}</div>}
            <form onSubmit={handleSubmit}>
                <div className="form-group">
                    <label>Username / Email ID</label>
                    <input
                        type="text"
                        placeholder="e.g. name@demobank"
                        onChange={(e) => setFormData({...formData, username: e.target.value})}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Email Address</label>
                    <input
                        type="email"
                        placeholder="personal@email.com"
                        onChange={(e) => setFormData({...formData, email: e.target.value})}
                        required
                    />
                </div>
                <div className="form-group">
                    <label>Password</label>
                    <input
                        type="password"
                        placeholder="Min 6 characters"
                        onChange={(e) => setFormData({...formData, password: e.target.value})}
                        required
                    />
                </div>
                <button type="submit" className="btn btn-primary">Create Account</button>
            </form>
            <p style={{textAlign: 'center', marginTop: '1rem'}}>
                Already have an account? <Link to="/login">Login here</Link>
            </p>
        </div>
    );
};

export default Signup;
