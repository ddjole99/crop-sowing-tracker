import React, { useEffect, useState } from "react";
import http from "../api/http.js";
import { can } from "../auth/permissions";
import "../css/Setva.css";

export default function Setva() {
  const [setve, setSetve] = useState([]);
  const [parcele, setParcele] = useState([]);
  const [kulture, setKulture] = useState([]);
  const [statusi, setStatusi] = useState([]);
  const [aktivnosti, setAktivnosti] = useState([]);

  const [novaSetva, setNovaSetva] = useState({
    parcelaID: "",
    kulturaID: "",
    datumPocetka: "",
    datumZavrsetka: "",
    status: "",
    stavke: [],
  });

  const [novaStavka, setNovaStavka] = useState({
    aktivnostID: "",
    naziv: "",
    datum: "",
    cena: "",
  });

  const [prikazDetalja, setPrikazDetalja] = useState(null);
  const [editIndex, setEditIndex] = useState(null);

  const [isEditing, setIsEditing] = useState(false);
  const [editSetva, setEditSetva] = useState(null);
  const [editStavka, setEditStavka] = useState({ aktivnostID: "", naziv: "", datum: "", cena: "" });
  const [editStavkaIndex, setEditStavkaIndex] = useState(null);

  useEffect(() => {
    http.get("/setve").then((res) => setSetve(res.data));
    http.get("/parcele").then((res) => setParcele(res.data));
    http.get("/kulture").then((res) => setKulture(res.data));
    http.get("/enums/statusi-setve").then((res) => setStatusi(res.data));
    http.get("/aktivnost").then((res) => setAktivnosti(res.data));
  }, []);

  const dodajStavku = () => {
    if (!novaStavka.aktivnostID || !novaStavka.naziv || !novaStavka.datum || !novaStavka.cena) {
      alert("Popuni sva polja za aktivnost!");
      return;
    }

    if (editIndex !== null) {
      const nove = [...novaSetva.stavke];
      nove[editIndex] = novaStavka;
      setNovaSetva({ ...novaSetva, stavke: nove });
      setEditIndex(null);
    } else {
      setNovaSetva({ ...novaSetva, stavke: [...novaSetva.stavke, novaStavka] });
    }

    setNovaStavka({ aktivnostID: "", naziv: "", datum: "", cena: "" });
  };

  const izmeniStavku = (index) => {
    setNovaStavka(novaSetva.stavke[index]);
    setEditIndex(index);
  };

  const obrisiStavku = (index) => {
    const nove = novaSetva.stavke.filter((_, i) => i !== index);
    setNovaSetva({ ...novaSetva, stavke: nove });
  };

  const sacuvajSetvu = () => {
    const nova = novaSetva;
    if (!novaSetva.parcelaID || !novaSetva.kulturaID) {
      alert("Sistem ne može da sačuva setvu \nMorate izabrati parcelu i kulturu pre čuvanja!");
      return;
    }
    http
      .post("/setve", nova)
      .then(() => {
        alert("✅ Setva uspešno sačuvana!");
        http.get("/setve").then((res) => setSetve(res.data));
        setNovaSetva({
          parcelaID: "",
          kulturaID: "",
          datumPocetka: "",
          datumZavrsetka: "",
          status: "",
          stavke: [],
        });
      })
      .catch((e) => {
        const naslovGreske = "Sistem ne može da sačuva setvu";
        if (e.response?.status === 400 && e.response?.data) {
          const poruke = Object.values(e.response.data).join("\n");
          alert(`${naslovGreske}\n\n${poruke}`);
        } else {
          alert(`${naslovGreske}: ${e?.message || "Nepoznata greška"}`);
        }
      });
  };

  const obrisiSetvu = (id) => {
    if (!window.confirm("Da li ste sigurni da želite da obrišete ovu setvu?")) return;
    http
      .delete(`/setve/${id}`)
      .then(() => setSetve(setve.filter((s) => s.setvaID !== id)))
      .catch(() => alert("Sistem ne može da obriše setvu"));
  };

  const otvoriDetalje = (id) => {
    http
      .get(`/setve/${id}`)
      .then((res) => {
        setPrikazDetalja(res.data);
        setEditSetva({
          ...res.data,
          stavke: res.data.stavke ? [...res.data.stavke] : [],
        });
        setIsEditing(false);
        setEditStavka({ aktivnostID: "", naziv: "", datum: "", cena: "" });
        setEditStavkaIndex(null);
      })
      .catch((e) => {
        const naslovGreske = "Sistem ne može da učita setvu";
        alert(`${naslovGreske}\n\nRazlog: ${e.message || "Server nije dostupan"}`);
      });
  };

  const startEdit = () => setIsEditing(true);

  const cancelEdit = () => {
    setIsEditing(false);
    setEditSetva({
      ...prikazDetalja,
      stavke: prikazDetalja?.stavke ? [...prikazDetalja.stavke] : [],
    });
    setEditStavka({ aktivnostID: "", naziv: "", datum: "", cena: "" });
    setEditStavkaIndex(null);
  };

  const editStavkaStart = (index) => {
    setEditStavka(editSetva.stavke[index]);
    setEditStavkaIndex(index);
  };

  const editStavkaDelete = (index) => {
    const nove = editSetva.stavke.filter((_, i) => i !== index);
    setEditSetva({ ...editSetva, stavke: nove });
  };

  const editStavkaSave = () => {
    if (!editStavka.naziv || !editStavka.aktivnostID || !editStavka.datum || !editStavka.cena) {
      alert("Popuni naziv, tip, datum i cenu!");
      return;
    }

    const nove = [...editSetva.stavke];
    if (editStavkaIndex !== null) {
      nove[editStavkaIndex] = editStavka;
    } else {
      nove.push(editStavka);
    }

    setEditSetva({ ...editSetva, stavke: nove });
    setEditStavka({ aktivnostID: "", naziv: "", datum: "", cena: "" });
    setEditStavkaIndex(null);
  };

  const sacuvajIzmeneSetve = () => {
    http
      .put(`/setve/${editSetva.setvaID}`, editSetva)
      .then(() => {
        alert("✅ Setva uspešno izmenjena!");
        http.get("/setve").then((res) => setSetve(res.data));
        setPrikazDetalja(editSetva);
        setIsEditing(false);
      })
      .catch((e) => {
        console.error("❌ Sistem ne može da izmeni setvu:", e);
        alert("❌ Sistem ne može da izmeni setvu");
      });
  };

  const exportSetveXlsx = async () => {
    try {
      const res = await http.get("/setve/export/xlsx", {
        responseType: "blob",
      });
      const url = URL.createObjectURL(new Blob([res.data]));
      const link = document.createElement("a");
      link.href = url;
      link.download = "setve.xlsx";
      link.click();
      URL.revokeObjectURL(url);
    } catch (e) {
      console.error("❌ Export XLSX greška:", e);
      alert("❌ Greška pri exportu XLSX!");
    }
  };

  const exportSetvePdf = async () => {
    try {
      const res = await http.get("/setve/export/pdf", {
        responseType: "blob",
      });
      const url = URL.createObjectURL(new Blob([res.data], { type: "application/pdf" }));
      const link = document.createElement("a");
      link.href = url;
      link.download = "setve.pdf";
      link.click();
      URL.revokeObjectURL(url);
    } catch (e) {
      console.error("❌ Export PDF greška:", e);
      alert("❌ Greška pri exportu PDF!");
    }
  };

  return (
    <div className="setva-container">
      <h2>🌱 Upravljanje setvama</h2>
      <div className="export-actions">
        <button className="btn-export-xlsx" onClick={exportSetveXlsx}>Export XLSX</button>
        <button className="btn-export-pdf" onClick={exportSetvePdf}>Export PDF</button>
      </div>
      <table className="setva-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Parcela</th>
            <th>Kultura</th>
            <th>Datum početka</th>
            <th>Datum završetka</th>
            <th>Status</th>
            <th>Akcije</th>
          </tr>
        </thead>
        <tbody>
          {setve.map((s) => {
            const k = kulture.find((kul) => kul.kulturaID === s.kulturaID);
            return (
              <tr key={s.setvaID}>
                <td>{s.setvaID}</td>
                <td>{parcele.find((p) => p.parcelaID === s.parcelaID)?.naziv || "N/A"}</td>
                <td>{k ? `${k.naziv} (${k.sorta})` : "N/A"}</td>
                <td>{s.datumPocetka}</td>
                <td>{s.datumZavrsetka}</td>
                <td>{s.status}</td>
                <td>
                  <button className="btn-details" onClick={() => otvoriDetalje(s.setvaID)}>Detalji</button>
                  {can("DELETE") && (
                    <button className="btn-delete" onClick={() => obrisiSetvu(s.setvaID)}>Obriši</button>
                  )}
                </td>
              </tr>
            );
          })}
        </tbody>
      </table>

      {prikazDetalja && (
        <div className="detalji-modal">
          <div className="detalji-content">
            <h3>Detalji setve #{prikazDetalja.setvaID}</h3>
            {!isEditing ? (
              <>
                <p><b>Parcela:</b> {parcele.find((p) => p.parcelaID === prikazDetalja.parcelaID)?.naziv}</p>
                <p>
                  <b>Kultura:</b> {(() => {
                    const k = kulture.find((kul) => kul.kulturaID === prikazDetalja.kulturaID);
                    return k ? `${k.naziv} (${k.sorta})` : "N/A";
                  })()}
                </p>
                <p><b>Datum početka:</b> {prikazDetalja.datumPocetka}</p>
                <p><b>Datum završetka:</b> {prikazDetalja.datumZavrsetka}</p>
                <p><b>Status:</b> {prikazDetalja.status}</p>
              </>
            ) : (
              <div className="form-row">
                <select
                  value={editSetva?.parcelaID || ""}
                  onChange={(e) => setEditSetva({ ...editSetva, parcelaID: e.target.value })}
                >
                  <option value="">-- Izaberi parcelu --</option>
                  {parcele.map((p) => (
                    <option key={p.parcelaID} value={p.parcelaID}>{p.naziv}</option>
                  ))}
                </select>

                <select
                  value={editSetva?.kulturaID || ""}
                  onChange={(e) => setEditSetva({ ...editSetva, kulturaID: e.target.value })}
                >
                  <option value="">-- Izaberi kulturu --</option>
                  {kulture.map((k) => (
                    <option key={k.kulturaID} value={k.kulturaID}>
                      {k.naziv} ({k.sorta})
                    </option>
                  ))}
                </select>

                <input
                  type="date"
                  value={editSetva?.datumPocetka || ""}
                  onChange={(e) => setEditSetva({ ...editSetva, datumPocetka: e.target.value })}
                />
                <input
                  type="date"
                  value={editSetva?.datumZavrsetka || ""}
                  onChange={(e) => setEditSetva({ ...editSetva, datumZavrsetka: e.target.value })}
                />

                <select
                  value={editSetva?.status || ""}
                  onChange={(e) => setEditSetva({ ...editSetva, status: e.target.value })}
                >
                  <option value="">-- Status setve --</option>
                  {statusi.map((st) => (
                    <option key={st} value={st}>{st}</option>
                  ))}
                </select>
              </div>
            )}

            {/* Stavke sekcija */}
            {(isEditing || prikazDetalja?.stavke?.length > 0) && (
              <div>
                <h4>🌿 Aktivnosti</h4>
                {isEditing && (
                  <div className="form-row">
                    <input
                      type="text"
                      placeholder="Naziv aktivnosti"
                      value={editStavka.naziv}
                      onChange={(e) => setEditStavka({ ...editStavka, naziv: e.target.value })}
                    />
                    <select
                      value={editStavka.aktivnostID}
                      onChange={(e) => setEditStavka({ ...editStavka, aktivnostID: e.target.value })}
                    >
                      <option value="">-- Izaberi tip --</option>
                      {aktivnosti.map((a) => (
                        <option key={a.aktivnostID} value={a.aktivnostID}>{a.tipAktivnosti}</option>
                      ))}
                    </select>
                    <input
                      type="date"
                      value={editStavka.datum}
                      onChange={(e) => setEditStavka({ ...editStavka, datum: e.target.value })}
                    />
                    <input
                      type="number"
                      placeholder="Cena(RSD)"
                      value={editStavka.cena}
                      onChange={(e) => setEditStavka({ ...editStavka, cena: e.target.value })}
                    />
                    <button className="btn-add" onClick={editStavkaSave}>
                      {editStavkaIndex !== null ? "Ažuriraj stavku" : "Dodaj stavku"}
                    </button>
                  </div>
                )}
                <table className="stavke-table">
                  <thead>
                    <tr>
                      <th>Naziv aktivnosti</th>
                      <th>Tip aktivnosti</th>
                      <th>Datum</th>
                      <th>Cena</th>
                      {isEditing && <th>Akcije</th>}
                    </tr>
                  </thead>
                  <tbody>
                    {(isEditing ? editSetva.stavke : prikazDetalja.stavke).map((stavka, i) => {
                      const aktivnost = aktivnosti.find((a) => a.aktivnostID === Number(stavka.aktivnostID));
                      return (
                        <tr key={i}>
                          <td>{stavka.naziv || "N/A"}</td>
                          <td>{aktivnost ? aktivnost.tipAktivnosti : "N/A"}</td>
                          <td>{stavka.datum}</td>
                          <td>{stavka.cena}</td>
                          {isEditing && (
                            <td>
                              <button className="btn-details" onClick={() => editStavkaStart(i)}>Izmeni</button>
                              <button className="btn-delete" onClick={() => editStavkaDelete(i)}>Obriši</button>
                            </td>
                          )}
                        </tr>
                      );
                    })}
                  </tbody>
                </table>
              </div>
            )}

            <div className="modal-actions">
              {!isEditing ? (
                <>
                  {can("EDIT") && <button onClick={startEdit} className="btn-edit">Izmeni</button>}
                  <button onClick={() => setPrikazDetalja(null)} className="btn-close">Zatvori</button>
                </>
              ) : (
                <>
                  <button onClick={sacuvajIzmeneSetve} className="btn-save">Sačuvaj izmene</button>
                  <button onClick={cancelEdit} className="btn-cancel">Otkaži</button>
                </>
              )}
            </div>
          </div>
        </div>
      )}

      {can("WRITE") && (
        <div className="add-section">
          <h3>➕ Dodaj novu setvu</h3>
          <div className="form-row">
            <select value={novaSetva.parcelaID} onChange={(e) => setNovaSetva({ ...novaSetva, parcelaID: e.target.value })}>
              <option value="">-- Izaberi parcelu --</option>
              {parcele.map((p) => (
                <option key={p.parcelaID} value={p.parcelaID}>{p.naziv}</option>
              ))}
            </select>

            <select value={novaSetva.kulturaID} onChange={(e) => setNovaSetva({ ...novaSetva, kulturaID: e.target.value })}>
              <option value="">-- Izaberi kulturu --</option>
              {kulture.map((k) => (
                <option key={k.kulturaID} value={k.kulturaID}>
                  {k.naziv} ({k.sorta})
                </option>
              ))}
            </select>

            <input type="date" value={novaSetva.datumPocetka} onChange={(e) => setNovaSetva({ ...novaSetva, datumPocetka: e.target.value })} />
            <input type="date" value={novaSetva.datumZavrsetka} onChange={(e) => setNovaSetva({ ...novaSetva, datumZavrsetka: e.target.value })} />
            <select value={novaSetva.status} onChange={(e) => setNovaSetva({ ...novaSetva, status: e.target.value })}>
              <option value="">-- Status setve --</option>
              {statusi.map((st) => (
                <option key={st} value={st}>{st}</option>
              ))}
            </select>
          </div>

          <h4>🌿 Dodaj aktivnosti (stavke)</h4>
          <div className="form-row">
            <input
              type="text"
              placeholder="Naziv aktivnosti"
              value={novaStavka.naziv}
              onChange={(e) => setNovaStavka({ ...novaStavka, naziv: e.target.value })}
            />
            <select value={novaStavka.aktivnostID} onChange={(e) => setNovaStavka({ ...novaStavka, aktivnostID: e.target.value })}>
              <option value="">-- Izaberi aktivnost --</option>
              {aktivnosti.map((a) => (
                <option key={a.aktivnostID} value={a.aktivnostID}>{a.tipAktivnosti}</option>
              ))}
            </select>
            <input type="date" value={novaStavka.datum} onChange={(e) => setNovaStavka({ ...novaStavka, datum: e.target.value })} />
            <input type="number" placeholder="Cena(RSD)" value={novaStavka.cena} onChange={(e) => setNovaStavka({ ...novaStavka, cena: e.target.value })} />
            <button className="btn-add" onClick={dodajStavku}>
              {editIndex !== null ? "Ažuriraj" : "Dodaj stavku"}
            </button>
          </div>

          {novaSetva.stavke.length > 0 && (
            <table className="stavke-table">
              <thead>
                <tr>
                  <th>Aktivnost</th>
                  <th>Datum</th>
                  <th>Cena</th>
                  <th>Akcije</th>
                </tr>
              </thead>
              <tbody>
                {novaSetva.stavke.map((stavka, i) => {
                  const aktivnost = aktivnosti.find((a) => a.aktivnostID === Number(stavka.aktivnostID));
                  return (
                    <tr key={i}>
                      <td>{aktivnost ? `${stavka.naziv} (${aktivnost.tipAktivnosti})` : ""}</td>
                      <td>{stavka.datum}</td>
                      <td>{stavka.cena}</td>
                      <td>
                        <button className="btn-details" onClick={() => izmeniStavku(i)}>Izmeni</button>
                        <button className="btn-delete" onClick={() => obrisiStavku(i)}>Obriši</button>
                      </td>
                    </tr>
                  );
                })}
              </tbody>
            </table>
          )}

          <button className="btn-save" onClick={sacuvajSetvu}>Sačuvaj setvu</button>
        </div>
      )}
    </div>
  );
}
