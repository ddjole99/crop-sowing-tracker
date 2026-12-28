package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.MainEntity;

@Entity
@Table(name = "aktivnost")
public class Aktivnost implements MainEntity{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aktivnostID;
    
    private String naziv;
    
    @Enumerated(EnumType.STRING)
    private TipAktivnosti tipAktivnosti;

    public Aktivnost() {
    }

    public Aktivnost(Long aktivnostID) {
        this.aktivnostID = aktivnostID;
    }

    public Aktivnost(Long aktivnostID, String naziv, TipAktivnosti tipAktivnosti) {
        this.aktivnostID = aktivnostID;
        this.naziv = naziv;
        this.tipAktivnosti = tipAktivnosti;
    }

    public Long getAktivnostID() {
        return aktivnostID;
    }

    public void setAktivnostID(Long aktivnostID) {
        this.aktivnostID = aktivnostID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public TipAktivnosti getTipAktivnosti() {
        return tipAktivnosti;
    }

    public void setTipAktivnosti(TipAktivnosti tipAktivnosti) {
        this.tipAktivnosti = tipAktivnosti;
    }

    @Override
    public String toString() {
        return naziv;
    }
}
