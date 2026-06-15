import axios from 'axios';

const api = axios.create({
  baseURL: '/api',
  headers: { 'Content-Type': 'application/json' },
});

// Response interceptor for error handling
api.interceptors.response.use(
  response => response,
  error => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

export const weatherService = {
  getCurrent: city => api.get(`/weather/current/${encodeURIComponent(city)}`),
  search:     city => api.get(`/weather/search?city=${encodeURIComponent(city)}`),
  getForecast: city => api.get(`/weather/forecast/${encodeURIComponent(city)}`),
  getHistory:  (city, hours = 24) => api.get(`/weather/history/${encodeURIComponent(city)}?hours=${hours}`),
  getCities:   () => api.get('/weather/cities'),
};

export const userService = {
  getFavorites:      () => api.get('/user/favorites'),
  addFavorite:    city => api.post(`/user/favorites/${encodeURIComponent(city)}`),
  removeFavorite: city => api.delete(`/user/favorites/${encodeURIComponent(city)}`),
  getAlerts:         () => api.get('/user/alerts'),
  createAlert:    data => api.post('/user/alerts', data),
  deleteAlert:      id => api.delete(`/user/alerts/${id}`),
};

export default api;
