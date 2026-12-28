package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.MainEntity;

@Entity
@Table(name = "setva")
public class Setva implements MainEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long setvaID;
    
    @ManyToOne
    @JoinColumn(name = "administratorID")
    private Administrator administrator;
    
    @ManyToOne
    @JoinColumn(name = "parcelaID")
    private Parcela parcela;
    
    @ManyToOne
    @JoinColumn(name = "kulturaID")
    private Kultura kultura;
    
    @Temporal(TemporalType.DATE)
    private Date datumPocetka;
    
    @Temporal(TemporalType.DATE)
    private Date datumZavrsetka;
    
    @Enumerated(EnumType.STRING)
    private Status status;
    
    @OneToMany(mappedBy="setva", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StavkaSetve> stavke = new ArrayList<>();

    public Setva() {
    }

    public Setva(Long setvaID) {
        this.setvaID = setvaID;
    }

    public Setva(Long setvaID, Administrator administrator, Parcela parcela, Kultura kultura, Date datumPocetka, Date datumZavrsetka, Status status) {
        this.setvaID = setvaID;
        this.administrator = administrator;
        this.parcela = parcela;
        this.kultura = kultura;
        this.datumPocetka = datumPocetka;
        this.datumZavrsetka = datumZavrsetka;
        this.status = status;
    }

    public Long getSetvaID() {
        return setvaID;
    }

    public void setSetvaID(Long setvaID) {
        this.setvaID = setvaID;
    }

    public Administrator getAdministrator() {
        return administrator;
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;
    }

    public Parcela getParcela() {
        return parcela;
    }

    public Date getDatumPocetka() {
        return datumPocetka;
    }

    public void setDatumPocetka(Date datumPocetka) {
        this.datumPocetka = datumPocetka;
    }

    public Date getDatumZavrsetka() {
        return datumZavrsetka;
    }

    public void setDatumZavrsetka(Date datumZavrsetka) {
        this.datumZavrsetka = datumZavrsetka;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setParcela(Parcela parcela) {
        this.parcela = parcela;
    }

    public Kultura getKultura() {
        return kultura;
    }

    public void setKultura(Kultura kultura) {
        this.kultura = kultura;
    }

    public List<StavkaSetve> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaSetve> stavke) {
        this.stavke = stavke;
    }

    @Override
    public String toString() {
        return "Setva{" + "ID:" + setvaID + "administrator=" + administrator + ", parcela=" + parcela + ", kultura=" + kultura + ", stavke=" + stavke + '}';
    }
    
    public void dodajStavku(StavkaSetve stavka){
        stavka.setSetva(this);
        this.stavke.add(stavka);
    }
    
    public void obrisiStavku(StavkaSetve stavka){
        stavka.setSetva(null);
        this.stavke.remove(stavka);
    }
}
