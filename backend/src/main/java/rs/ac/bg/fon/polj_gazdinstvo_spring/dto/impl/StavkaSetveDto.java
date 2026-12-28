package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.Date;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.Dto;


public class StavkaSetveDto implements Dto {

    private Long rb;
    
    
    private String naziv;
    
    @Min(value = 0, message = "Cena mora biti veća ili jednaka nuli.")
    private Double cena;
    
    @NotNull(message = "Datum aktivnosti je obavezan.")
    private Date datum;
    
    
    private Long setvaID;
    
    @NotNull(message = "AktivnostID je obavezan.")
    private Long aktivnostID;
    
    public StavkaSetveDto() {
    }

    public StavkaSetveDto(Long rb, double cena, Date datum) {
        this.rb = rb;
        this.cena = cena;
        this.datum = datum;
    }

    public StavkaSetveDto(Long rb,String naziv, Double cena, Date datum, Long setvaID, Long aktivnostID) {
        this.rb = rb;
        this.naziv=naziv;
        this.cena = cena;
        this.datum = datum;
        this.setvaID = setvaID;
        this.aktivnostID = aktivnostID;
    }

    public Long getSetvaID() {
        return setvaID;
    }

    public void setSetvaID(Long setvaID) {
        this.setvaID = setvaID;
    }

    public void setRb(Long rb) {
        this.rb = rb;
    }

    public Long getRb() {
        return rb;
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

    public Long getAktivnostID() {
        return aktivnostID;
    }

    public void setAktivnostID(Long aktivnost) {
        this.aktivnostID = aktivnost;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    
}
