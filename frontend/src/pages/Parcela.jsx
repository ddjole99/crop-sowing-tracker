import React, { useEffect, useState } from "react";
import http from "../api/http";
import { can } from "../auth/permissions";
import "../css/Parcela.css";

export const Parcela = () => {
  const [data, setData] = useState([]);
  const [filteredData, setFilteredData] = useState([]);
  const [search, setSearch] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [showForm, setShowForm] = useState(false);
  const [showDetails, setShowDetails] = useState(false);
  const [editMode, setEditMode] = useState(false);
  const [formData, setFormData] = useState({ naziv: "", lokacija: "", povrsina: "" });
  const [selectedParcela, setSelectedParcela] = useState(null);
  const [editId, setEditId] = useState(null);

  useEffect(() => {
    fetchParcele();
  }, []);

  const fetchParcele = () => {
    setLoading(true);
    http
      .get("/parcele")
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
      (p) =>
        p.naziv.toLowerCase().includes(value) ||
        (p.lokacija && p.lokacija.toLowerCase().includes(value))
    );
    setFilteredData(filtered);
  };

  const handleRefresh = () => {
    setSearch("");
    fetchParcele();
  };

  const openDetails = (parcela) => {
    setSelectedParcela(parcela);
    setShowDetails(true);
  };

  const handleDelete = (id) => {
    if (window.confirm("Da li ste sigurni da želite da obrišete ovu parcelu?")) {
      http
        .delete(`/parcele/${id}`)
        .then(() => {
          alert("Parcela je obrisana.");
          fetchParcele();
        })
        .catch((e) => {
          const naslovGreske = "Sistem ne može da obriše parcelu";
          const detalji = e.response?.data?.message || "Parcela je povezana sa drugim podacima.";
          alert(`${naslovGreske}\n\nRazlog: ${detalji}`);
        });
    }
  };

  const openAddForm = () => {
    setEditMode(false);
    setFormData({ naziv: "", lokacija: "", povrsina: "" });
    setShowForm(true);
  };

  const openEditForm = (parcela) => {
    setEditMode(true);
    setEditId(parcela.parcelaID);
    setFormData({
      naziv: parcela.naziv,
      lokacija: parcela.lokacija,
      povrsina: parcela.povrsina,
    });
    setShowForm(true);
  };

  const handleFormChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleFormSubmit = (e) => {
    e.preventDefault();
    if (!formData.naziv.trim() || !formData.lokacija.trim()) {
      alert("Naziv i lokacija su obavezni!");
      return;
    }

    const request = editMode
      ? http.put(`/parcele/${editId}`, formData)
      : http.post("/parcele", formData);

    request
      .then(() => {
        alert(editMode ? "Parcela je izmenjena!" : "Parcela je dodata!");
        setShowForm(false);
        fetchParcele();
      })
      .catch((e) => {
        const naslovGreske = editMode 
          ? "Sistem ne može da izmeni parcelu" 
          : "Sistem ne može da kreira novu parcelu";

        if (e.response?.status === 400 && e.response?.data) {
          const poruke = Object.values(e.response.data).join("\n");
          alert(`${naslovGreske}\n${poruke}`);
        } else {
          alert(`${naslovGreske}: ${e?.message || "Nepoznata greška"}`);
        }
      });
  };

  return (
    <div className="parcela-container">
      <h2 className="parcela-title">🏡 Upravljanje parcelama</h2>

      <div className="toolbar">
        <input
          type="text"
          placeholder="🔍 Pretraži po nazivu ili lokaciji..."
          value={search}
          onChange={handleSearchChange}
          className="search-input"
        />
        <button onClick={handleRefresh} className="toolbar-btn refresh-btn">🔄 Osveži</button>
        {can("WRITE") && (
          <button onClick={openAddForm} className="toolbar-btn add-btn">➕ Dodaj parcelu</button>
        )}
      </div>

      {loading && <p>Učitavanje...</p>}
      {error && <p style={{ color: "red" }}>Greška: {error}</p>}

      {filteredData.length === 0 && !loading ? (
        <p>Nema pronađenih parcela.</p>
      ) : (
        <table className="parcela-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Naziv</th>
              <th>Lokacija</th>
              <th>Površina (ha)</th>
              <th>Akcije</th>
            </tr>
          </thead>
          <tbody>
            {filteredData.map((p) => (
              <tr key={p.parcelaID}>
                <td>{p.parcelaID}</td>
                <td>{p.naziv}</td>
                <td>{p.lokacija}</td>
                <td>{p.povrsina}</td>
                <td>
                  <button className="details-btn" onClick={() => openDetails(p)}>🔍 Detalji</button>
                  {can("EDIT") && (
                    <button className="edit-btn" onClick={() => openEditForm(p)}>✏️ Izmeni</button>
                  )}
                  {can("DELETE") && (
                    <button className="delete-btn" onClick={() => handleDelete(p.parcelaID)}>🗑 Obriši</button>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}

      {/* MODAL ZA DETALJE - SADA BEZ PORUKE */}
      {showDetails && selectedParcela && (
        <div className="modal-overlay">
          <div className="modal">
            <h3>📄 Detalji parcele</h3>
            <div className="details-view">
              <div className="details-row">
                <span className="details-label">ID:</span> <span>{selectedParcela.parcelaID}</span>
              </div>
              <div className="details-row">
                <span className="details-label">Naziv:</span> <span>{selectedParcela.naziv}</span>
              </div>
              <div className="details-row">
                <span className="details-label">Lokacija:</span> <span>{selectedParcela.lokacija}</span>
              </div>
              <div className="details-row">
                <span className="details-label">Površina:</span> <span>{selectedParcela.povrsina} ha</span>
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
            <h3>{editMode ? "✏️ Izmeni parcelu" : "➕ Dodaj novu parcelu"}</h3>
            <form onSubmit={handleFormSubmit} className="form">
              <label>Naziv:</label>
              <input type="text" name="naziv" value={formData.naziv} onChange={handleFormChange} required />
              <label>Lokacija:</label>
              <input type="text" name="lokacija" value={formData.lokacija} onChange={handleFormChange} required />
              <label>Površina (ha):</label>
              <input type="number" name="povrsina" step="0.1" min="0" value={formData.povrsina} onChange={handleFormChange} required />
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

export default Parcela;