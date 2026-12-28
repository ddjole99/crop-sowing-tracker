package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.TipAktivnosti;

public class AktivnostDto {

    private Long aktivnostID;

    @NotBlank(message = "Naziv aktivnosti je obavezan.")
    @Size(max = 50, message = "Naziv aktivnosti može imati najviše 50 karaktera.")
    private String naziv;
    
    @NotNull(message = "Tip aktivnosti je obavezan.")
    private TipAktivnosti tipAktivnosti;

    public AktivnostDto() {
    }

    
    public AktivnostDto(Long aktivnostID, String naziv, TipAktivnosti tipAktivnosti) {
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
}
