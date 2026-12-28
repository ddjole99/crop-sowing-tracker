
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import './App.css';
import { Pocetna } from './pages/Pocetna';
import Setva from './pages/Setva';
import { Parcela } from './pages/Parcela';
import { Kultura } from './pages/Kultura';
import { Footer } from './components/Footer';
import { Header } from './components/Header';
import Login from "./pages/Login";
import Register from "./pages/Register";

function App() {
  return (
    <BrowserRouter>
      <Header></Header>
      <Routes>
        <Route path="/" element={<Pocetna />} />
        <Route path="/setve" element={<Setva />} />
        <Route path="/parcele" element={<Parcela />} />
        <Route path="/kulture" element={<Kultura />} />

        <Route path="/login" element={<Login onSuccess={() => (window.location.href = "/")} />} />
        <Route path="/register" element={<Register onSuccess={() => (window.location.href = "/login")} />} />



      </Routes>

      <Footer></Footer>
    </BrowserRouter>
  );
}

export default App;
