package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.MainEntity;

@Entity
public class Parcela implements MainEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long parcelaID;

    private String naziv;
    private String lokacija;
    private Double povrsina;

    public Parcela() {
    }

    public Parcela(Long parcelaID) {
        this.parcelaID = parcelaID;
    }

    public Parcela(Long parcelaID, String naziv, String lokacija, Double povrsina) {
        this.parcelaID = parcelaID;
        this.naziv = naziv;
        this.lokacija = lokacija;
        this.povrsina = povrsina;
    }

    public Long getParcelaID() {
        return parcelaID;
    }

    public void setParcelaID(Long parcelaID) {
        this.parcelaID = parcelaID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getLokacija() {
        return lokacija;
    }

    public void setLokacija(String lokacija) {
        this.lokacija = lokacija;
    }

    public Double getPovrsina() {
        return povrsina;
    }

    public void setPovrsina(Double povrsina) {
        this.povrsina = povrsina;
    }

    @Override
    public String toString() {
        return naziv + "-" + lokacija + "-" + povrsina + "ha";
    }
}
