import React, { useState } from 'react';
import { FiSearch } from 'react-icons/fi';
import './SearchBar.css';

export default function SearchBar({ onSearch, loading }) {
  const [city, setCity] = useState('');

  const handleSubmit = (e) => {
    e.preventDefault();
    if (city.trim()) onSearch(city.trim());
  };

  return (
    <form className="search-bar" onSubmit={handleSubmit}>
      <div className="search-input-wrapper">
        <FiSearch size={18} className="search-icon" />
        <input
          type="text"
          value={city}
          onChange={e => setCity(e.target.value)}
          placeholder="Search city... (e.g. Hyderabad, London, Tokyo)"
          className="search-input"
          disabled={loading}
        />
        <button type="submit" className="search-btn" disabled={loading || !city.trim()}>
          {loading ? 'Searching...' : 'Search'}
        </button>
      </div>
    </form>
  );
}
