import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import '../css/Pocetna.css';
import WeatherWidget from '../components/WeatherWidget';

export const Pocetna = () => {
  const navigate = useNavigate();
  const [admin, setAdmin] = useState(null);

  
  useEffect(() => {
    const storedUser = localStorage.getItem('me');
    if (storedUser) {
      try {
        setAdmin(JSON.parse(storedUser));
      } catch (err) {
        console.error('Greška pri parsiranju korisnika iz localStorage-a:', err);
      }
    }
  }, []);

  const handleLogout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('me');
    setAdmin(null);
    navigate('/');
  };

  return (
    <div className="pocetna-container">
      <header className="header-bar">
        

        {admin ? (
          <div className="user-section">
            <p className="welcome-msg">
              Dobrodošli, <strong>{admin.username}</strong> 👋
            </p>
            <button className="btn-logout" onClick={handleLogout}>
              🚪 Odjavi se
            </button>
          </div>
        ) : (
          <div className="auth-links">
            <button className="btn-login" onClick={() => navigate('/login')}>
              🔑 Prijava
            </button>
            <button className="btn-register" onClick={() => navigate('/register')}>
              📝 Registracija
            </button>
          </div>
        )}
      </header>

      {admin && (
        <nav className="nav-menu">
          <button className="nav-btn" onClick={() => navigate('/setve')}>
            🌱 Setva
          </button>
          <button className="nav-btn" onClick={() => navigate('/parcele')}>
            🏡 Parcele
          </button>
          <button className="nav-btn" onClick={() => navigate('/kulture')}>
            🌾 Kulture
          </button>
        </nav>
      )}

      <main className="page">
  <section className="dashboard">
    <div className="dashboard__head">
      <h2 className="dashboard__title">Pregled sistema</h2>
      <p className="dashboard__desc">
        Ovde možete upravljati svim aspektima vašeg gazdinstva – od unosa parcela,
        praćenja setve i kultura, do evidencije troškova i prinosa.
      </p>
    </div>

    <div className="dashboard__grid">
      <div className="dashboard__left">
        <WeatherWidget />
      </div>

      <div className="dashboard__right">
        <div className="hero">
          <div className="hero__overlay" />
          <div className="hero__text">
            <h3>Planiraj radove pametno</h3>
            <p>
              Prati vetar i padavine pre prskanja, setve ili đubrenja.
              Sve na jednom mestu.
            </p>
          </div>
        </div>
      </div>
    </div>
  </section>
</main>

    </div>
  );
};
