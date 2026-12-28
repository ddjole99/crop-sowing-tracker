package rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.Dto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Status;

public class SetvaDto implements Dto {

    private Long setvaID;
    // postavlja server na osnovu prijavljenog korisnika
    private Long administratorID;

    @NotNull(message = "Parcela je obavezna.")
    private Long parcelaID;

    @NotNull(message = "Kultura je obavezna.")
    private Long kulturaID;

    @NotNull(message = "Datum početka je obavezan.")
    private Date datumPocetka;

    @NotNull(message = "Datum završetka je obavezan.")
    private Date datumZavrsetka;
    
    @NotNull(message = "Status setve je obavezan.")
    private Status status;
    
    @Valid
    private List<StavkaSetveDto> stavke=new ArrayList<>();

    public SetvaDto() {
    }

    public SetvaDto(Long setvaID) {
        this.setvaID = setvaID;
    }

    public SetvaDto(Long setvaID, Long administratorID, Long parcelaID, Long kulturaID, Date datumPocetka, Date datumZavrsetka, Status status) {
        this.setvaID = setvaID;
        this.administratorID = administratorID;
        this.parcelaID = parcelaID;
        this.kulturaID = kulturaID;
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

    public Long getAdministratorID() {
        return administratorID;
    }

    public void setAdministratorID(Long administrator) {
        this.administratorID = administrator;
    }

    public Long getParcelaID() {
        return parcelaID;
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

    public void setParcelaID(Long parcela) {
        this.parcelaID = parcela;
    }

    public Long getKulturaID() {
        return kulturaID;
    }

    public void setKulturaID(Long kultura) {
        this.kulturaID = kultura;
    }

    public List<StavkaSetveDto> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaSetveDto> stavke) {
        this.stavke = stavke;
    }

}
