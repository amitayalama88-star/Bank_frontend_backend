import React, { useState, useEffect } from 'react';
import axios from 'axios';

const Dashboard = () => {
    const username = localStorage.getItem('username');
    const role = localStorage.getItem('role');
    const token = localStorage.getItem('token');
    
    const userId = localStorage.getItem('userId');
    const [users, setUsers] = useState([]);
    const [myAccount, setMyAccount] = useState(null);
    const [accountLoading, setAccountLoading] = useState(true);
    const [accountError, setAccountError] = useState('');
    const [transactions, setTransactions] = useState([]);
    const [transactionsLoading, setTransactionsLoading] = useState(false);
    const [transferData, setTransferData] = useState({ toUser: '', amount: '' });
    const [message, setMessage] = useState({ text: '', type: '' });

    useEffect(() => {
        if (role === 'ADMIN') {
            fetchUsers();
            fetchTransactions();
        } else {
            fetchMyAccount();
        }
    }, [role]);

    useEffect(() => {
        if (role !== 'ADMIN' && myAccount) {
            fetchTransactions();
        }
    }, [myAccount, role]);

    const fetchMyAccount = async () => {
        setAccountLoading(true);
        setAccountError('');
        const headers = { Authorization: `Bearer ${token}` };

        try {
            if (userId) {
                const res = await axios.get(`http://localhost:8080/accounts/by-user-id/${userId}`, { headers });
                setMyAccount(res.data);
                return;
            }
            const res = await axios.get('http://localhost:8080/accounts/by-username', {
                headers,
                params: { username }
            });
            setMyAccount(res.data);
        } catch (err) {
            setAccountError('No bank account found. Try signing up again or contact support.');
            console.error('Failed to fetch account info', err);
        } finally {
            setAccountLoading(false);
        }
    };

    const fetchUsers = async () => {
        try {
            const res = await axios.get('http://localhost:8080/auth/users', {
                headers: { Authorization: `Bearer ${token}` }
            });
            setUsers(res.data);
        } catch (err) {
            console.error("Failed to fetch users");
        }
    };

    const fetchTransactions = async () => {
        setTransactionsLoading(true);
        const headers = { Authorization: `Bearer ${token}` };
        try {
            const url = role === 'ADMIN'
                ? 'http://localhost:8080/transactions'
                : 'http://localhost:8080/transactions/by-username';
            const config = role === 'ADMIN'
                ? { headers }
                : { headers, params: { username } };
            const res = await axios.get(url, config);
            setTransactions(res.data);
        } catch (err) {
            console.error('Failed to fetch transactions', err);
            setTransactions([]);
        } finally {
            setTransactionsLoading(false);
        }
    };

    const formatAmount = (amount) =>
        `$${Number(amount).toLocaleString(undefined, { minimumFractionDigits: 2 })}`;

    const formatTimestamp = (timestamp) =>
        new Date(timestamp).toLocaleString();

    const renderTransactionTable = (title) => (
        <div className="card shadow" style={{ marginTop: '30px' }}>
            <h2 style={{ textAlign: 'left', borderBottom: '2px solid #eee', paddingBottom: '10px' }}>
                {title}
            </h2>
            {transactionsLoading ? (
                <div className="loader" style={{ marginTop: '20px' }}>Loading transaction logs...</div>
            ) : transactions.length === 0 ? (
                <p style={{ color: '#666', marginTop: '20px' }}>No transactions recorded yet.</p>
            ) : (
                <div className="table-wrap" style={{ marginTop: '20px' }}>
                    <table className="user-table">
                        <thead>
                            <tr>
                                <th>Date</th>
                                <th>Type</th>
                                <th>From</th>
                                <th>To</th>
                                <th>Amount</th>
                                <th>Description</th>
                            </tr>
                        </thead>
                        <tbody>
                            {transactions.map((tx) => (
                                <tr key={tx.id}>
                                    <td>{formatTimestamp(tx.timestamp)}</td>
                                    <td><span className="badge">{tx.type}</span></td>
                                    <td>{tx.fromUsername || tx.fromAccountNumber || '—'}</td>
                                    <td>{tx.toUsername || tx.toAccountNumber || '—'}</td>
                                    <td><strong>{formatAmount(tx.amount)}</strong></td>
                                    <td>{tx.description || '—'}</td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            )}
            <p style={{ color: '#888', fontSize: '0.85rem', marginTop: '15px', marginBottom: 0 }}>
                Transaction logs are immutable and cannot be edited or deleted.
            </p>
        </div>
    );

    const handleTransfer = async (e) => {
        e.preventDefault();
        setMessage({ text: 'Processing...', type: 'info' });
        try {
            await axios.post('http://localhost:8080/accounts/transfer-by-name', {
                fromUser: username,
                toUser: transferData.toUser,
                amount: transferData.amount
            }, {
                headers: { Authorization: `Bearer ${token}` }
            });
            setMessage({ text: 'Transfer Successful!', type: 'success' });
            setTransferData({ toUser: '', amount: '' });
            fetchMyAccount();
            fetchTransactions();
        } catch (err) {
            setMessage({ text: 'Transfer Failed. Check balance or recipient.', type: 'error' });
        }
    };

    const deleteUser = async (id) => {
        if (!window.confirm("Are you sure?")) return;
        try {
            await axios.delete(`http://localhost:8080/auth/users/${id}`, {
                headers: { Authorization: `Bearer ${token}` }
            });
            fetchUsers();
        } catch (err) {
            alert("Failed to delete user");
        }
    };

    const handleLogout = () => {
        localStorage.clear();
        window.location.href = '/login';
    };

    if (!token) return <div className="container">Please login first.</div>;

    return (
        <div className="container">
            <div className="card shadow" style={{marginBottom: '30px', display: 'flex', justifyContent: 'space-between', alignItems: 'center', background: 'linear-gradient(135deg, #1a4f8b 0%, #2c3e50 100%)', color: 'white'}}>
                <div>
                    <h1 style={{margin: 0}}>Hello, {username}</h1>
                    <span className="badge" style={{background: 'rgba(255,255,255,0.2)', color: 'white', marginTop: '10px', display: 'inline-block'}}>
                        {role} ACCOUNT
                    </span>
                </div>
                <button onClick={handleLogout} className="btn btn-danger" style={{width: 'auto'}}>Logout</button>
            </div>

            {role === 'ADMIN' ? (
                <>
                    <div className="card shadow">
                        <h2 style={{textAlign: 'left', borderBottom: '2px solid #eee', paddingBottom: '10px'}}>User Management</h2>
                        <table className="user-table">
                            <thead>
                                <tr><th>ID</th><th>Username</th><th>Email</th><th>Action</th></tr>
                            </thead>
                            <tbody>
                                {users.map(u => (
                                    <tr key={u.id}>
                                        <td>{u.id}</td>
                                        <td><strong>{u.username}</strong></td>
                                        <td>{u.email}</td>
                                        <td>{u.role !== 'ADMIN' && <button onClick={() => deleteUser(u.id)} className="btn btn-danger" style={{padding: '5px 15px'}}>Remove</button>}</td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>
                    {renderTransactionTable('Immutable Transaction Logs')}
                </>
            ) : (
                <div style={{display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '30px'}}>
                    <div className="card shadow" style={{borderLeft: '5px solid #27ae60'}}>
                        <h2 style={{textAlign: 'left'}}>My Portfolio</h2>
                        {accountLoading ? (
                            <div className="loader">Loading account details...</div>
                        ) : myAccount ? (
                            <div style={{marginTop: '20px'}}>
                                <p style={{color: '#666', marginBottom: '5px'}}>Available Balance</p>
                                <div style={{fontSize: '3rem', color: '#2c3e50', fontWeight: 'bold'}}>
                                    ${Number(myAccount.balance).toLocaleString(undefined, {minimumFractionDigits: 2})}
                                </div>
                                <div style={{marginTop: '20px', padding: '15px', background: '#f8f9fa', borderRadius: '8px'}}>
                                    <p style={{margin: 0, fontSize: '0.9rem', color: '#666'}}>Account Number</p>
                                    <code style={{fontSize: '1.1rem', color: '#1a4f8b'}}>{myAccount.accountNumber}</code>
                                </div>
                            </div>
                        ) : (
                            <div className="alert alert-error" style={{marginTop: '20px'}}>{accountError}</div>
                        )}
                    </div>

                    <div className="card shadow" style={{borderLeft: '5px solid #1a4f8b'}}>
                        <h2 style={{textAlign: 'left'}}>Quick Transfer</h2>
                        {message.text && (
                            <div className={`alert ${message.type === 'error' ? 'alert-error' : ''}`} 
                                 style={{backgroundColor: message.type === 'success' ? '#dcfce7' : '', color: message.type === 'success' ? '#166534' : ''}}>
                                {message.text}
                            </div>
                        )}
                        <form onSubmit={handleTransfer}>
                            <div className="form-group">
                                <label>Recipient Username</label>
                                <input 
                                    type="text" 
                                    placeholder="e.g. b@demobank" 
                                    value={transferData.toUser}
                                    onChange={e => setTransferData({...transferData, toUser: e.target.value})}
                                    required 
                                    style={{fontSize: '1rem'}}
                                />
                            </div>
                            <div className="form-group">
                                <label>Amount to Send ($)</label>
                                <input 
                                    type="number" 
                                    placeholder="0.00" 
                                    value={transferData.amount}
                                    onChange={e => setTransferData({...transferData, amount: e.target.value})}
                                    required 
                                    style={{fontSize: '1.2rem', fontWeight: 'bold'}}
                                />
                            </div>
                            <button type="submit" className="btn btn-primary" style={{marginTop: '10px', padding: '12px'}}>Send Funds Securely</button>
                        </form>
                    </div>
                    {renderTransactionTable('Transaction History')}
                </div>
            )}
        </div>
    );
};

export default Dashboard;
