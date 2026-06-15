import React, { useEffect, useState } from 'react';
import { toast } from 'react-toastify';
import { useWeather } from '../hooks/useWeather';
import { useAuth } from '../context/AuthContext';
import { userService } from '../services/api';
import SearchBar from '../components/SearchBar';
import WeatherCard from '../components/WeatherCard';
import TemperatureChart from '../components/TemperatureChart';
import './Dashboard.css';

const DEFAULT_CITY = 'Hyderabad';

export default function Dashboard() {
  const { weather, forecast, history, loading, error, fetchWeather, fetchHistory } = useWeather();
  const { user } = useAuth();
  const [favorites, setFavorites] = useState(new Set());

  useEffect(() => {
    fetchWeather(DEFAULT_CITY);
    fetchHistory(DEFAULT_CITY);
  }, []);

  useEffect(() => {
    if (user) {
      userService.getFavorites()
        .then(res => setFavorites(new Set(res.data.data)))
        .catch(() => {});
    }
  }, [user]);

  const handleSearch = async (city) => {
    await fetchWeather(city);
    await fetchHistory(city);
  };

  const handleFavorite = async (city) => {
    if (!user) { toast.info('Login to save favorites'); return; }
    try {
      if (favorites.has(city)) {
        await userService.removeFavorite(city);
        setFavorites(prev => { const s = new Set(prev); s.delete(city); return s; });
        toast.success(`${city} removed from favorites`);
      } else {
        await userService.addFavorite(city);
        setFavorites(prev => new Set([...prev, city]));
        toast.success(`${city} saved to favorites`);
      }
    } catch {
      toast.error('Failed to update favorites');
    }
  };

  return (
    <div className="dashboard">
      <div className="dashboard-hero">
        <h1>Real-time Weather</h1>
        <p>Search any city for live weather updates</p>
        <SearchBar onSearch={handleSearch} loading={loading} />
      </div>

      <div className="dashboard-content">
        {error && <div className="error-banner">⚠ {error}</div>}

        {loading && (
          <div className="loading-cards">
            {[1,2].map(i => <div key={i} className="skeleton-card" />)}
          </div>
        )}

        {!loading && weather && (
          <>
            <WeatherCard
              data={weather}
              onAddFavorite={handleFavorite}
              isFavorite={favorites.has(weather.city)}
            />
            <TemperatureChart history={history} forecast={forecast} />
          </>
        )}

        {!loading && !weather && !error && (
          <div className="empty-state">
            <span>🌤</span>
            <p>Search a city to see weather data</p>
          </div>
        )}
      </div>
    </div>
  );
}
