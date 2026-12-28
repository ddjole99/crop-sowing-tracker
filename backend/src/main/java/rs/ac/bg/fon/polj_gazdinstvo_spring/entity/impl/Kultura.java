package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.MainEntity;

@Entity
@Table(name = "kultura")
public class Kultura implements MainEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kulturaID;

    private String naziv;
    private String sorta;
    //private String imageUrl;

    public Kultura() {
    }

    public Kultura(Long kulturaID) {
        this.kulturaID = kulturaID;
    }

    public Kultura(Long kulturaID, String naziv, String sorta) {
        this.kulturaID = kulturaID;
        this.naziv = naziv;
        this.sorta = sorta;
    }

    public Long getKulturaID() {
        return kulturaID;
    }

    public void setKulturaID(Long kulturaID) {
        this.kulturaID = kulturaID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getSorta() {
        return sorta;
    }

    public void setSorta(String sorta) {
        this.sorta = sorta;
    }

    @Override
    public String toString() {
        return naziv + "-" + sorta;
    }
}
