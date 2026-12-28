package rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.SetvaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.StavkaSetveDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Kultura;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Parcela;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Setva;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.DtoEntityMapper;
@Component
public class SetvaMapper implements DtoEntityMapper<SetvaDto, Setva> {

    @Autowired
    private StavkaSetveMapper stavkaMapper;

    @Override
    public SetvaDto toDto(Setva e) {
        if (e == null) {
            return null;
        }
        SetvaDto dto = new SetvaDto();
        dto.setSetvaID(e.getSetvaID());
        dto.setAdministratorID(e.getAdministrator() != null ? e.getAdministrator().getAdministratorID() : null);
        dto.setParcelaID(e.getParcela() != null ? e.getParcela().getParcelaID() : null);
        dto.setKulturaID(e.getKultura() != null ? e.getKultura().getKulturaID() : null);
        dto.setDatumPocetka(e.getDatumPocetka());
        dto.setDatumZavrsetka(e.getDatumZavrsetka());
        dto.setStatus(e.getStatus()); 
        dto.setStavke(stavkaMapper.toDtoList(e.getStavke()));
        return dto;
    }

    @Override
    public Setva toEntity(SetvaDto t) {
        if (t == null) {
            return null;
        }
        Setva s = new Setva();
        s.setSetvaID(t.getSetvaID());
        s.setDatumPocetka(t.getDatumPocetka());
        s.setDatumZavrsetka(t.getDatumZavrsetka());
        s.setStatus(t.getStatus());
        if (t.getAdministratorID() != null) {
            s.setAdministrator(new Administrator(t.getAdministratorID()));
        }
        if (t.getParcelaID() != null) {
            s.setParcela(new Parcela(t.getParcelaID()));
        }
        if (t.getKulturaID() != null) {
            s.setKultura(new Kultura(t.getKulturaID()));
        }
        if (t.getStavke() != null) {
        s.setStavke(stavkaMapper.toEntityList(t.getStavke()));
        s.getStavke().forEach(st -> st.setSetva(s)); // одржава bidirectional везу
    }
        return s;
    }

}
