import React, { useState } from 'react';
import SearchBar from '../components/SearchBar';
import { weatherService } from '../services/api';
import { toast } from 'react-toastify';
import './ForecastPage.css';

export default function ForecastPage() {
  const [forecast, setForecast] = useState(null);
  const [loading, setLoading]   = useState(false);

  const handleSearch = async (city) => {
    setLoading(true);
    try {
      const res = await weatherService.getForecast(city);
      setForecast(res.data.data);
    } catch (err) {
      toast.error(err.response?.data?.message || 'Failed to fetch forecast');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="forecast-page">
      <div className="forecast-hero">
        <h1>7-Day Forecast</h1>
        <p>Plan ahead with accurate weekly forecasts</p>
        <SearchBar onSearch={handleSearch} loading={loading} />
      </div>

      {loading && <div className="forecast-loading">Fetching forecast...</div>}

      {forecast && (
        <div className="forecast-content">
          <h2>{forecast.city}, {forecast.country}</h2>
          <div className="forecast-grid">
            {forecast.forecasts.map((day, i) => {
              const date = new Date(day.date);
              const label = i === 0 ? 'Today'
                : i === 1 ? 'Tomorrow'
                : date.toLocaleDateString([], { weekday: 'long' });
              return (
                <div key={i} className={"forecast-card" + (i === 0 ? ' today' : '')}>
                  <div className="forecast-day">{label}</div>
                  <div className="forecast-date">
                    {date.toLocaleDateString([], { month: 'short', day: 'numeric' })}
                  </div>
                  <img src={day.iconUrl} alt={day.description} className="forecast-icon" />
                  <div className="forecast-desc">{day.description}</div>
                  <div className="forecast-temps">
                    <span className="temp-max">{Math.round(day.maxTemp)}deg</span>
                    <span className="temp-min">{Math.round(day.minTemp)}deg</span>
                  </div>
                  <div className="forecast-meta">
                    <span>💧 {day.humidity}%</span>
                    <span>💨 {day.windSpeed} m/s</span>
                  </div>
                </div>
              );
            })}
          </div>
        </div>
      )}

      {!forecast && !loading && (
        <div className="empty-state">
          <span>📅</span>
          <p>Search a city to see the 7-day forecast</p>
        </div>
      )}
    </div>
  );
}
