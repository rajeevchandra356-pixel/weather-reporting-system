import React from 'react';
import { WiHumidity, WiStrongWind, WiBarometer, WiThermometer } from 'react-icons/wi';
import { FiEye, FiMapPin } from 'react-icons/fi';
import './WeatherCard.css';

export default function WeatherCard({ data, onAddFavorite, isFavorite }) {
  if (!data) return null;

  const time = new Date(data.fetchedAt).toLocaleTimeString([], {
    hour: '2-digit', minute: '2-digit',
  });

  return (
    <div className="weather-card">
      <div className="weather-card-header">
        <div className="city-info">
          <FiMapPin size={14} />
          <h2>{data.city}, {data.country}</h2>
        </div>
        <span className="updated-time">Updated {time}</span>
      </div>

      <div className="weather-main">
        <div className="temp-section">
          <img
            src={data.iconUrl}
            alt={data.description}
            className="weather-icon"
          />
          <div>
            <div className="temperature">{Math.round(data.temperature)}°C</div>
            <div className="description">{data.description}</div>
            <div className="feels-like">Feels like {Math.round(data.feelsLike)}°C</div>
          </div>
        </div>

        {onAddFavorite && (
          <button
            className={`fav-btn ${isFavorite ? 'fav-active' : ''}`}
            onClick={() => onAddFavorite(data.city)}
          >
            {isFavorite ? '★ Saved' : '☆ Save'}
          </button>
        )}
      </div>

      <div className="weather-stats">
        <div className="stat">
          <WiHumidity size={24} color="#4a9eff" />
          <div>
            <span className="stat-value">{data.humidity}%</span>
            <span className="stat-label">Humidity</span>
          </div>
        </div>
        <div className="stat">
          <WiStrongWind size={24} color="#4a9eff" />
          <div>
            <span className="stat-value">{data.windSpeed} m/s</span>
            <span className="stat-label">Wind</span>
          </div>
        </div>
        <div className="stat">
          <WiBarometer size={24} color="#4a9eff" />
          <div>
            <span className="stat-value">{data.pressure} hPa</span>
            <span className="stat-label">Pressure</span>
          </div>
        </div>
        <div className="stat">
          <FiEye size={18} color="#4a9eff" />
          <div>
            <span className="stat-value">{(data.visibility / 1000).toFixed(1)} km</span>
            <span className="stat-label">Visibility</span>
          </div>
        </div>
      </div>
    </div>
  );
}
