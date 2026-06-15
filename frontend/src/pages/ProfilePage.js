import React, { useState, useEffect } from 'react';
import { toast } from 'react-toastify';
import { useAuth } from '../context/AuthContext';
import { userService, weatherService } from '../services/api';
import WeatherCard from '../components/WeatherCard';
import './ProfilePage.css';

export default function ProfilePage() {
  const { user } = useAuth();
  const [favorites, setFavorites]     = useState([]);
  const [alerts, setAlerts]           = useState([]);
  const [favWeather, setFavWeather]   = useState([]);
  const [alertForm, setAlertForm]     = useState({ city: '', alertType: 'TEMPERATURE_ABOVE', thresholdValue: '' });
  const [loading, setLoading]         = useState(false);

  useEffect(() => {
    loadFavorites();
    loadAlerts();
  }, []);

  const loadFavorites = async () => {
    try {
      const res = await userService.getFavorites();
      const favList = [...res.data.data];
      setFavorites(favList);
      const weatherPromises = favList.map(city =>
        weatherService.getCurrent(city).then(r => r.data.data).catch(() => null)
      );
      const results = (await Promise.all(weatherPromises)).filter(Boolean);
      setFavWeather(results);
    } catch {}
  };

  const loadAlerts = async () => {
    try {
      const res = await userService.getAlerts();
      setAlerts(res.data.data);
    } catch {}
  };

  const removeFavorite = async (city) => {
    try {
      await userService.removeFavorite(city);
      await loadFavorites();
      toast.success(`${city} removed`);
    } catch { toast.error('Failed to remove'); }
  };

  const createAlert = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      await userService.createAlert({
        city: alertForm.city,
        alertType: alertForm.alertType,
        thresholdValue: parseFloat(alertForm.thresholdValue),
      });
      toast.success('Alert created!');
      setAlertForm({ city: '', alertType: 'TEMPERATURE_ABOVE', thresholdValue: '' });
      loadAlerts();
    } catch (err) {
      toast.error(err.response?.data?.message || 'Failed to create alert');
    } finally { setLoading(false); }
  };

  const deleteAlert = async (id) => {
    try {
      await userService.deleteAlert(id);
      setAlerts(prev => prev.filter(a => a.id !== id));
      toast.success('Alert removed');
    } catch { toast.error('Failed to delete alert'); }
  };

  return (
    <div className="profile-page">
      <div className="profile-header">
        <div className="profile-avatar">{user?.username?.[0]?.toUpperCase()}</div>
        <div>
          <h1>{user?.username}</h1>
          <p>{user?.email}</p>
        </div>
      </div>

      <div className="profile-grid">
        {/* Favorite Locations */}
        <section className="profile-section">
          <h2>Favorite Locations</h2>
          {favWeather.length === 0 && (
            <p className="empty-msg">No saved locations yet. Search and save cities from the dashboard.</p>
          )}
          <div className="fav-weather-list">
            {favWeather.map(w => (
              <div key={w.city} className="fav-weather-item">
                <WeatherCard data={w} />
                <button className="remove-btn" onClick={() => removeFavorite(w.city)}>
                  Remove
                </button>
              </div>
            ))}
          </div>
        </section>

        {/* Weather Alerts */}
        <section className="profile-section">
          <h2>Weather Alerts</h2>
          <form onSubmit={createAlert} className="alert-form">
            <input
              placeholder="City name"
              value={alertForm.city}
              onChange={e => setAlertForm({ ...alertForm, city: e.target.value })}
              required
            />
            <select
              value={alertForm.alertType}
              onChange={e => setAlertForm({ ...alertForm, alertType: e.target.value })}
            >
              <option value="TEMPERATURE_ABOVE">Temp above (°C)</option>
              <option value="TEMPERATURE_BELOW">Temp below (°C)</option>
              <option value="HUMIDITY_ABOVE">Humidity above (%)</option>
              <option value="WIND_SPEED_ABOVE">Wind speed above (m/s)</option>
            </select>
            <input
              type="number"
              placeholder="Threshold value"
              value={alertForm.thresholdValue}
              onChange={e => setAlertForm({ ...alertForm, thresholdValue: e.target.value })}
              required
            />
            <button type="submit" disabled={loading}>
              {loading ? 'Adding...' : 'Add Alert'}
            </button>
          </form>

          <div className="alerts-list">
            {alerts.length === 0 && (
              <p className="empty-msg">No active alerts.</p>
            )}
            {alerts.map(alert => (
              <div key={alert.id} className="alert-item">
                <div className="alert-info">
                  <span className="alert-city">{alert.city}</span>
                  <span className="alert-type">{alert.alertType.replace(/_/g, ' ')}</span>
                  <span className="alert-threshold">{alert.thresholdValue}</span>
                </div>
                <button className="delete-btn" onClick={() => deleteAlert(alert.id)}>✕</button>
              </div>
            ))}
          </div>
        </section>
      </div>
    </div>
  );
}
