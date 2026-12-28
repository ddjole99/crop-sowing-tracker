package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.Dto;

public class ParcelaDto implements Dto {

    private Long parcelaID;

    @NotBlank(message = "Naziv parcele je obavezan.")
    @Size(max = 50, message = "Naziv može imati najviše 50 karaktera.")
    private String naziv;

    @NotBlank(message = "Lokacija je obavezna.")
    @Size(max = 50, message = "Lokacija može imati najviše 50 karaktera.")
    private String lokacija;

    @NotNull(message = "Površina parcele je obavezna.")
    @Positive(message = "Površina mora biti veća od 0.")
    private double povrsina;

    public ParcelaDto() {
    }

    public ParcelaDto(Long parcelaID) {
        this.parcelaID = parcelaID;
    }

    
    public ParcelaDto(Long parcelaID, String naziv, String lokacija, double povrsina) {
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

    public double getPovrsina() {
        return povrsina;
    }

    public void setPovrsina(double povrsina) {
        this.povrsina = povrsina;
    }
}
