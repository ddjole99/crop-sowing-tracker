import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import http from "../api/http";
import "../css/auth.css";

export default function Register({ onSuccess }) {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    username: "",
    email: "",
    password: "",
  });
  const [loading, setLoading] = useState(false);
  const [err, setErr] = useState("");
  const [ok, setOk] = useState("");

  async function handleSubmit(e) {
    e.preventDefault();
    setErr("");
    setOk("");
    setLoading(true);

    try {
      await http.post("/auth/register", form);
      setOk("Uspešna registracija. Potvrdite nalog preko linka u mejlu.");

      // Nakon uspešne registracije — preusmeri na početnu posle 3 sekunde
      setTimeout(() => {
        navigate("/");
      }, 3000);
    } catch (e) {
      setErr(e.response?.data?.message || "Sistem ne može da registruje administratora");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="auth-wrap">
      <div className="auth-card">
        <h2>Kreiraj nalog</h2>
        <p>Registrujte se kao administrator vašeg gazdinstva</p>

        {err && <div className="auth-alert">{err}</div>}
        {ok && <div className="auth-success">{ok}</div>}

        <form onSubmit={handleSubmit} className="auth-form">
          <div className="field">
            <label>Korisničko ime</label>
            <input
              type="text"
              value={form.username}
              onChange={(e) =>
                setForm((f) => ({ ...f, username: e.target.value }))
              }
              required
            />
          </div>

          <div className="field">
            <label>Email</label>
            <input
              type="email"
              value={form.email}
              onChange={(e) =>
                setForm((f) => ({ ...f, email: e.target.value }))
              }
              required
            />
          </div>

          <div className="field">
            <label>Lozinka</label>
            <input
              type="password"
              value={form.password}
              onChange={(e) =>
                setForm((f) => ({ ...f, password: e.target.value }))
              }
              required
              minLength={6}
            />
          </div>

          <button className="btn-primary" disabled={loading}>
            {loading ? "Kreiranje..." : "Kreiraj nalog"}
          </button>
        </form>

        <div className="auth-footer">
          <span className="muted">Već imate nalog?</span>{" "}
          <button
            type="button"
            className="link-btn"
            onClick={() => navigate("/login")}
          >
            Prijavite se
          </button>
        </div>
      </div>
    </div>
  );
}
