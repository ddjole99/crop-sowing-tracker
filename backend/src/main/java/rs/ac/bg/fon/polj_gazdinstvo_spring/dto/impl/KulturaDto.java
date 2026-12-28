package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.Dto;

public class KulturaDto implements Dto{

    private Long kulturaID;

    @NotBlank(message = "Naziv kulture je obavezan.")
    @Size(max = 50, message = "Naziv kulture može imati najviše 50 karaktera.")
    private String naziv;

    @NotBlank(message = "Sorta je obavezna.")
    @Size(max = 50, message = "Sorta može imati najviše 50 karaktera.")
    private String sorta;

    public KulturaDto() {
    }

    public KulturaDto(Long kulturaID) {
        this.kulturaID = kulturaID;
    }

    
    public KulturaDto(Long kulturaID, String naziv, String sorta) {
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
}
