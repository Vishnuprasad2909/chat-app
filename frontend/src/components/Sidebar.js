import React, { useState, useEffect } from 'react';
import { userAPI, groupAPI } from '../services/api';
import { useAuth } from '../context/AuthContext';
import Avatar from './Avatar';

export default function Sidebar({ onSelectUser, onSelectGroup, selectedId }) {
  const { user, logout } = useAuth();
  const [tab, setTab] = useState('chats');
  const [users, setUsers] = useState([]);
  const [groups, setGroups] = useState([]);
  const [search, setSearch] = useState('');
  const [showNewGroup, setShowNewGroup] = useState(false);
  const [groupName, setGroupName] = useState('');
  const [selectedMembers, setSelectedMembers] = useState([]);

  useEffect(() => {
    userAPI.getAll().then(({ data }) =>
      setUsers(data.filter(u => u.id !== user.id))
    );
    groupAPI.getUserGroups(user.id).then(({ data }) => setGroups(data));
  }, [user.id]);

  const handleSearch = async (e) => {
    const val = e.target.value;
    setSearch(val);
    if (val.trim()) {
      const { data } = await userAPI.search(val);
      setUsers(data.filter(u => u.id !== user.id));
    } else {
      const { data } = await userAPI.getAll();
      setUsers(data.filter(u => u.id !== user.id));
    }
  };

  const createGroup = async () => {
    if (!groupName.trim() || selectedMembers.length === 0) return;
    const { data } = await groupAPI.create({
      name: groupName,
      createdBy: user.id,
      members: selectedMembers,
    });
    setGroups(prev => [...prev, data]);
    setShowNewGroup(false);
    setGroupName('');
    setSelectedMembers([]);
  };

  const toggleMember = (id) => {
    setSelectedMembers(prev =>
      prev.includes(id) ? prev.filter(m => m !== id) : [...prev, id]
    );
  };

  return (
    <div className="sidebar">
      <div className="sidebar-header">
        <div className="d-flex align-items-center gap-2">
          <Avatar name={user.name} size="sm" />
          <h5>{user.name}</h5>
        </div>
        <button className="btn btn-sm text-white" onClick={logout} title="Logout">
          <i className="bi bi-box-arrow-right fs-5"></i>
        </button>
      </div>

      <div className="search-box">
        <input placeholder="Search users..." value={search} onChange={handleSearch} />
      </div>

      <div className="sidebar-tabs">
        <button className={tab === 'chats' ? 'active' : ''} onClick={() => setTab('chats')}>
          <i className="bi bi-chat me-1"></i> Chats
        </button>
        <button className={tab === 'groups' ? 'active' : ''} onClick={() => setTab('groups')}>
          <i className="bi bi-people me-1"></i> Groups
        </button>
      </div>

      <div className="user-list">
        {tab === 'chats' && users.map(u => (
          <div
            key={u.id}
            className={`user-item ${selectedId === u.id ? 'active' : ''}`}
            onClick={() => onSelectUser(u)}
          >
            <Avatar name={u.name} status={u.status} />
            <div className="user-info">
              <div className="name">{u.name}</div>
              <div className="preview">{u.status === 'ONLINE' ? '● Online' : 'Offline'}</div>
            </div>
          </div>
        ))}

        {tab === 'groups' && (
          <>
            <div className="p-2">
              <button
                className="btn btn-sm w-100 text-white"
                style={{ background: '#6c63ff' }}
                onClick={() => setShowNewGroup(!showNewGroup)}
              >
                <i className="bi bi-plus-circle me-1"></i> New Group
              </button>
            </div>

            {showNewGroup && (
              <div className="p-3 border-bottom" style={{ background: '#f8f9fa' }}>
                <input
                  className="form-control form-control-sm mb-2"
                  placeholder="Group name"
                  value={groupName}
                  onChange={e => setGroupName(e.target.value)}
                />
                <div style={{ maxHeight: 120, overflowY: 'auto' }}>
                  {users.map(u => (
                    <div key={u.id} className="form-check">
                      <input
                        className="form-check-input"
                        type="checkbox"
                        checked={selectedMembers.includes(u.id)}
                        onChange={() => toggleMember(u.id)}
                        id={`m-${u.id}`}
                      />
                      <label className="form-check-label" htmlFor={`m-${u.id}`}>{u.name}</label>
                    </div>
                  ))}
                </div>
                <button className="btn btn-sm btn-success mt-2 w-100" onClick={createGroup}>
                  Create
                </button>
              </div>
            )}

            {groups.map(g => (
              <div
                key={g.id}
                className={`user-item ${selectedId === `g-${g.id}` ? 'active' : ''}`}
                onClick={() => onSelectGroup(g)}
              >
                <div className="avatar" style={{ background: '#10b981' }}>
                  <i className="bi bi-people-fill" style={{ fontSize: 18 }}></i>
                </div>
                <div className="user-info">
                  <div className="name">{g.name}</div>
                  <div className="preview">{g.members?.length || 0} members</div>
                </div>
              </div>
            ))}
          </>
        )}
      </div>
    </div>
  );
}
