package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.Date;
import org.springframework.aot.generate.GeneratedTypeReference;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.MainEntity;

@Entity
@Table(name = "stavkasetve")
public class StavkaSetve implements MainEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rb;

    private String naziv;
    
    @ManyToOne
    @JoinColumn(name = "setvaID")
    private Setva setva; 
    
 
    private Double cena;

    @Temporal(TemporalType.DATE)
    private Date datum;

    @ManyToOne
    @JoinColumn(name = "aktivnostID")
    private Aktivnost aktivnost;
 
    public StavkaSetve() {
    }

    public StavkaSetve(Long rb, String naziv, Setva setva, Double cena, Date datum, Aktivnost aktivnost) {
        this.rb = rb;
        this.naziv = naziv;
        this.setva = setva;
        this.cena = cena;
        this.datum = datum;
        this.aktivnost = aktivnost;
    }

   

    

    public Setva getSetva() {
        return setva;
    }

    public void setSetva(Setva setva) {
        this.setva = setva;
    }

   

    public Long getRb() {
        return rb;
    }

    public void setRb(Long rb) {
        this.rb = rb;
    }

    public Double getCena() {
        return cena;
    }

    public void setCena(Double cena) {
        this.cena = cena;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    public Aktivnost getAktivnost() {
        return aktivnost;
    }

    public void setAktivnost(Aktivnost aktivnost) {
        this.aktivnost = aktivnost;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }
    
    

    @Override
    public String toString() {
        return "StavkaSetve{" + "rb: " + rb + "cena=" + cena + ", datum=" + datum + ", aktivnost=" + aktivnost + '}';
    }
}
