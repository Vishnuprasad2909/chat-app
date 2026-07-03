import axios from 'axios';

const API = axios.create({ baseURL: 'http://localhost:8081' });

API.interceptors.request.use((config) => {
  const token = localStorage.getItem('chatapp_token');
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

export const authAPI = {
  register: (data) => API.post('/api/auth/register', data),
  login:    (data) => API.post('/api/auth/login', data),
};

export const userAPI = {
  getAll:   ()        => API.get('/api/users'),
  search:   (keyword) => API.get(`/api/users/search?keyword=${keyword}`),
  getById:  (id)      => API.get(`/api/users/${id}`),
};

export const chatAPI = {
  getHistory:      (userId, otherId) => API.get(`/api/chat/history/${userId}/${otherId}`),
  getGroupHistory: (groupId)         => API.get(`/api/chat/group/${groupId}`),
};

export const groupAPI = {
  create:       (data)   => API.post('/api/groups', data),
  getUserGroups:(userId) => API.get(`/api/groups/user/${userId}`),
};

export default API;
