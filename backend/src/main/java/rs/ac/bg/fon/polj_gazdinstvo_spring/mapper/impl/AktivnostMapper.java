package rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl;

import org.springframework.stereotype.Component;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.AktivnostDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Aktivnost;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.DtoEntityMapper;

@Component
public class AktivnostMapper implements DtoEntityMapper<AktivnostDto, Aktivnost> {

    @Override
    public AktivnostDto toDto(Aktivnost e) {
        if (e == null) {
            return null;
        }
        return new AktivnostDto(e.getAktivnostID(), e.getNaziv(), e.getTipAktivnosti());
    }

    @Override
    public Aktivnost toEntity(AktivnostDto t) {
        if (t == null) {
            return null;
        }
        Aktivnost a = new Aktivnost();
        a.setAktivnostID(t.getAktivnostID());
        a.setNaziv(t.getNaziv());
        a.setTipAktivnosti(t.getTipAktivnosti());
        return a;
    }

}
