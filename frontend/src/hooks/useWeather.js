import { useState, useCallback } from 'react';
import { weatherService } from '../services/api';

export function useWeather() {
  const [weather,  setWeather]  = useState(null);
  const [forecast, setForecast] = useState(null);
  const [history,  setHistory]  = useState([]);
  const [loading,  setLoading]  = useState(false);
  const [error,    setError]    = useState(null);

  const fetchWeather = useCallback(async (city) => {
    setLoading(true);
    setError(null);
    try {
      const [wRes, fRes] = await Promise.all([
        weatherService.getCurrent(city),
        weatherService.getForecast(city),
      ]);
      setWeather(wRes.data.data);
      setForecast(fRes.data.data);
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to fetch weather data');
    } finally {
      setLoading(false);
    }
  }, []);

  const fetchHistory = useCallback(async (city, hours = 24) => {
    try {
      const res = await weatherService.getHistory(city, hours);
      setHistory(res.data.data);
    } catch (err) {
      console.error('History fetch error:', err);
    }
  }, []);

  return { weather, forecast, history, loading, error, fetchWeather, fetchHistory };
}
