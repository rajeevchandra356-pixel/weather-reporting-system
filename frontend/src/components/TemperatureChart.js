import React from 'react';
import {
  LineChart, Line, XAxis, YAxis, CartesianGrid,
  Tooltip, ResponsiveContainer, Area, AreaChart
} from 'recharts';
import './TemperatureChart.css';

const CustomTooltip = ({ active, payload, label }) => {
  if (active && payload?.length) {
    return (
      <div className="chart-tooltip">
        <p className="label">{label}</p>
        {payload.map((p, i) => (
          <p key={i} style={{ color: p.color }}>
            {p.name}: {p.value}°C
          </p>
        ))}
      </div>
    );
  }
  return null;
};

export default function TemperatureChart({ history, forecast }) {
  const historyData = (history || []).map(h => ({
    time: new Date(h.fetchedAt).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' }),
    temp: Math.round(h.temperature),
    humidity: h.humidity,
  }));

  const forecastData = (forecast?.forecasts || []).map(f => ({
    time: new Date(f.date).toLocaleDateString([], { weekday: 'short', month: 'short', day: 'numeric' }),
    max: f.maxTemp,
    min: f.minTemp,
    avg: f.avgTemp,
  }));

  return (
    <div className="charts-grid">
      {historyData.length > 0 && (
        <div className="chart-card">
          <h3>Temperature History (24h)</h3>
          <ResponsiveContainer width="100%" height={200}>
            <AreaChart data={historyData}>
              <defs>
                <linearGradient id="tempGrad" x1="0" y1="0" x2="0" y2="1">
                  <stop offset="5%" stopColor="#4a9eff" stopOpacity={0.3} />
                  <stop offset="95%" stopColor="#4a9eff" stopOpacity={0} />
                </linearGradient>
              </defs>
              <CartesianGrid strokeDasharray="3 3" stroke="rgba(255,255,255,0.05)" />
              <XAxis dataKey="time" tick={{ fill: '#64748b', fontSize: 11 }} />
              <YAxis tick={{ fill: '#64748b', fontSize: 11 }} unit="°" />
              <Tooltip content={<CustomTooltip />} />
              <Area
                type="monotone" dataKey="temp" name="Temperature"
                stroke="#4a9eff" fill="url(#tempGrad)" strokeWidth={2}
              />
            </AreaChart>
          </ResponsiveContainer>
        </div>
      )}

      {forecastData.length > 0 && (
        <div className="chart-card">
          <h3>7-Day Temperature Range</h3>
          <ResponsiveContainer width="100%" height={200}>
            <LineChart data={forecastData}>
              <CartesianGrid strokeDasharray="3 3" stroke="rgba(255,255,255,0.05)" />
              <XAxis dataKey="time" tick={{ fill: '#64748b', fontSize: 11 }} />
              <YAxis tick={{ fill: '#64748b', fontSize: 11 }} unit="°" />
              <Tooltip content={<CustomTooltip />} />
              <Line type="monotone" dataKey="max" name="Max" stroke="#ef4444" strokeWidth={2} dot={{ r: 3 }} />
              <Line type="monotone" dataKey="avg" name="Avg" stroke="#4a9eff" strokeWidth={2} dot={{ r: 3 }} />
              <Line type="monotone" dataKey="min" name="Min" stroke="#22c55e" strokeWidth={2} dot={{ r: 3 }} />
            </LineChart>
          </ResponsiveContainer>
        </div>
      )}
    </div>
  );
}
