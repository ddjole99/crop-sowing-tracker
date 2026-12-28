import { useEffect, useMemo, useState } from "react";
import { getWeather } from "../api/weatherApi";
import "../css/weather.css";

function formatTime(isoString) {
  const d = new Date(isoString);
  return d.toLocaleString("sr-Latn-RS", {
    weekday: "short",
    hour: "2-digit",
    minute: "2-digit",
  });
}

export default function WeatherWidget({
  lat: defaultLat = 44.7866,
  lon: defaultLon = 20.4489,
  title = "Vremenska prognoza",
}) {
  const [coords, setCoords] = useState({ lat: defaultLat, lon: defaultLon });
  const [geoErr, setGeoErr] = useState("");

  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [err, setErr] = useState("");


  useEffect(() => {
    if (!("geolocation" in navigator)) {
      setGeoErr("Pregledač ne podržava lokaciju.");
      return;
    }

    navigator.geolocation.getCurrentPosition(
      (pos) => {
        setCoords({
          lat: pos.coords.latitude,
          lon: pos.coords.longitude,
        });
      },
      (e) => {
       
        setGeoErr(e.message || "Lokacija nije dostupna (ostaje podrazumevana).");
      },
      {
        enableHighAccuracy: false,
        timeout: 8000,
        maximumAge: 60_000,
      }
    );
  }, []);


  useEffect(() => {
    let canceled = false;

    setLoading(true);
    setErr("");

    getWeather(coords.lat, coords.lon)
      .then((res) => {
        if (!canceled) setData(res.data);
      })
      .catch((e) => {
        if (!canceled) {
          const msg =
            e?.response?.data?.message ||
            e?.message ||
            "Greška pri učitavanju prognoze";
          setErr(msg);
        }
      })
      .finally(() => {
        if (!canceled) setLoading(false);
      });

    return () => {
      canceled = true;
    };
  }, [coords.lat, coords.lon]);

  const hourly = useMemo(() => data?.hourly24h ?? [], [data]);
  const forecast = useMemo(() => data?.forecast5d3h ?? [], [data]);

  return (
    <div className="weather-card">
      <div className="weather-card__header">
        <h3>{title}</h3>
        <div className="weather-card__meta">
          {geoErr ? `📍 ${geoErr}` : `📍 ${coords.lat.toFixed(3)}, ${coords.lon.toFixed(3)}`}
          {" "}
          {data?.fetchedAt
            ? `• Ažurirano: ${new Date(data.fetchedAt).toLocaleString("sr-Latn-RS")}`
            : ""}
        </div>
      </div>

      {loading && <div>Učitavanje…</div>}
      {!loading && err && <div className="weather-error">❌ {err}</div>}

      {!loading && !err && data && (
        <>
          <h4>Sledećih 24h (na 3h)</h4>
          <div className="weather-grid">
            {hourly.map((h, idx) => (
              <div key={idx} className="weather-item">
                <div className="t">{formatTime(h.time)}</div>
                <div className="temp">{Math.round(h.tempC)}°C</div>
                <div className="small">💨 {h.windSpeed} m/s</div>
                <div className="small">
                  🌧 {Math.round((h.precipitationProbability ?? 0) * 100)}%
                </div>
              </div>
            ))}
          </div>

          <h4 style={{ marginTop: 16 }}>5 dana (na 3h)</h4>
          <div className="weather-list">
            {forecast.map((h, idx) => (
              <div key={idx} className="weather-row">
                <span className="t">{formatTime(h.time)}</span>
                <span className="temp">{Math.round(h.tempC)}°C</span>
                <span className="small">💨 {h.windSpeed} m/s</span>
                <span className="small">
                  🌧 {Math.round((h.precipitationProbability ?? 0) * 100)}%
                </span>
              </div>
            ))}
          </div>
        </>
      )}
    </div>
  );
}
