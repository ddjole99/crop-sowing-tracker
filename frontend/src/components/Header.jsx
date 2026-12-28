import React from "react";
import { Link } from "react-router-dom";
import "../css/header.css";

export const Header = () => {
  return (
    <header className="header">
      <div className="header-inner">
        <h1>
          <Link to="/" className="home-link">
            🌾 Poljoprivredno gazdinstvo
          </Link>
        </h1>

        <p>Sistem za upravljanje setvom, parcelama i kulturama</p>

       
      </div>
    </header>
  );
};
