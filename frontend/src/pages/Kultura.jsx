import React, { useEffect, useState } from "react";
import http from "../api/http";
import { can } from "../auth/permissions";
import "../css/Kultura.css";

export const Kultura = () => {
  const [data, setData] = useState([]);
  const [filteredData, setFilteredData] = useState([]);
  const [search, setSearch] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [showForm, setShowForm] = useState(false);
  const [showDetails, setShowDetails] = useState(false);
  const [editMode, setEditMode] = useState(false);
  const [formData, setFormData] = useState({ naziv: "", sorta: "" });
  const [selectedKultura, setSelectedKultura] = useState(null);
  const [editId, setEditId] = useState(null);

  useEffect(() => {
    fetchKulture();
  }, []);

  const fetchKulture = () => {
    setLoading(true);
    http
      .get("/kulture")
      .then((res) => {
        const list = Array.isArray(res.data) ? res.data : [];
        setData(list);
        setFilteredData(list);
      })
      .catch((e) => setError(e?.response?.data?.message || e.message))
      .finally(() => setLoading(false));
  };

  const handleSearchChange = (e) => {
    const value = e.target.value.toLowerCase();
    setSearch(value);
    const filtered = data.filter(
      (k) =>
        k.naziv.toLowerCase().includes(value) ||
        (k.sorta && k.sorta.toLowerCase().includes(value))
    );
    setFilteredData(filtered);
  };

  const handleRefresh = () => {
    setSearch("");
    fetchKulture();
  };

  
  const openDetails = (kultura) => {
    setSelectedKultura(kultura);
    setShowDetails(true);
  };

  const handleDelete = (id) => {
    if (window.confirm("Da li ste sigurni da želite da obrišete ovu kulturu?")) {
      http
        .delete(`/kulture/${id}`)
        .then(() => {
          alert("Kultura je obrisana.");
          fetchKulture();
        })
        .catch((e) => {
          const naslovGreske = "Sistem ne može da obriše kulturu";
          const detalji = e.response?.data?.message || "Kultura je povezana sa drugim podacima.";
          alert(`${naslovGreske}\n\nRazlog: ${detalji}`);
        });
    }
  };

  const openAddForm = () => {
    setEditMode(false);
    setFormData({ naziv: "", sorta: "" });
    setShowForm(true);
  };

  const openEditForm = (kultura) => {
    setEditMode(true);
    setEditId(kultura.kulturaID);
    setFormData({ naziv: kultura.naziv, sorta: kultura.sorta });
    setShowForm(true);
  };

  const handleFormChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleFormSubmit = (e) => {
    e.preventDefault();
    if (!formData.naziv.trim()) {
      alert("Naziv je obavezan!");
      return;
    }

    const request = editMode
      ? http.put(`/kulture/${editId}`, formData)
      : http.post("/kulture", formData);

    request
      .then(() => {
        alert(editMode ? "Kultura je izmenjena!" : "Kultura je dodata!");
        setShowForm(false);
        fetchKulture();
      })
      .catch((e) => {
        const naslovGreske = editMode ? "Sistem ne može da izmeni kulturu" : "Sistem ne može da kreira novu kulturu";
        if (e.response?.status === 400 && e.response?.data) {
          const poruke = Object.values(e.response.data).join("\n");
          alert(`${naslovGreske}\n\n${poruke}`);
        } else {
          alert(`${naslovGreske}: ${e?.message || "Nepoznata greška"}`);
        }
      });
  };

  return (
    <div className="kultura-container">
      <h2 className="kultura-title">🌾 Upravljanje kulturama</h2>

      <div className="toolbar">
        <input
          type="text"
          placeholder="🔍 Pretraži po nazivu ili sorti..."
          value={search}
          onChange={handleSearchChange}
          className="search-input"
        />
        <button onClick={handleRefresh} className="toolbar-btn refresh-btn">🔄 Osveži</button>
        {can("WRITE") && (
          <button onClick={openAddForm} className="toolbar-btn add-btn">➕ Dodaj kulturu</button>
        )}
      </div>

      {loading && <p>Učitavanje...</p>}
      {error && <p style={{ color: "red" }}>Greška: {error}</p>}

      {filteredData.length === 0 && !loading ? (
        <p>Nema pronađenih kultura.</p>
      ) : (
        <table className="kultura-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Naziv</th>
              <th>Sorta</th>
              <th>Akcije</th>
            </tr>
          </thead>
          <tbody>
            {filteredData.map((k) => (
              <tr key={k.kulturaID}>
                <td>{k.kulturaID}</td>
                <td>{k.naziv}</td>
                <td>{k.sorta}</td>
                <td>
                  <button className="details-btn" onClick={() => openDetails(k)}>🔍 Detalji</button>
                  {can("EDIT") && (
                    <button className="edit-btn" onClick={() => openEditForm(k)}>✏️ Izmeni</button>
                  )}
                  {can("DELETE") && (
                    <button className="delete-btn" onClick={() => handleDelete(k.kulturaID)}>🗑 Obriši</button>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}

      
      {showDetails && selectedKultura && (
        <div className="modal-overlay">
          <div className="modal">
            <h3>📄 Detalji kulture</h3>
            <div className="details-view">
              <div className="details-row">
                <span className="details-label">ID:</span> <span>{selectedKultura.kulturaID}</span>
              </div>
              <div className="details-row">
                <span className="details-label">Naziv:</span> <span>{selectedKultura.naziv}</span>
              </div>
              <div className="details-row">
                <span className="details-label">Sorta:</span> <span>{selectedKultura.sorta || "Nema sorte"}</span>
              </div>
            </div>
            <div className="form-buttons">
              <button className="save-btn" onClick={() => setShowDetails(false)}>Zatvori</button>
            </div>
          </div>
        </div>
      )}

    
      {showForm && (
        <div className="modal-overlay">
          <div className="modal">
            <h3>{editMode ? "✏️ Izmeni kulturu" : "➕ Dodaj novu kulturu"}</h3>
            <form onSubmit={handleFormSubmit} className="form">
              <label>Naziv:</label>
              <input type="text" name="naziv" value={formData.naziv} onChange={handleFormChange} required />
              <label>Sorta:</label>
              <input type="text" name="sorta" value={formData.sorta} onChange={handleFormChange} />
              <div className="form-buttons">
                <button type="submit" className="save-btn">💾 Sačuvaj</button>
                <button type="button" className="cancel-btn" onClick={() => setShowForm(false)}>❌ Otkaži</button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default Kultura;