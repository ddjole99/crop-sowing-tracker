package rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl;

import org.springframework.stereotype.Component;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.ParcelaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Parcela;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.DtoEntityMapper;

@Component
public class ParcelaMapper implements DtoEntityMapper<ParcelaDto, Parcela> {

    @Override
    public ParcelaDto toDto(Parcela e) {
        if (e == null) {
            return null;
        }
        return new ParcelaDto(e.getParcelaID(), e.getNaziv(), e.getLokacija(), e.getPovrsina());
    }

    @Override
    public Parcela toEntity(ParcelaDto t) {
        if (t == null) {
            return null;
        }
        Parcela p = new Parcela();
        p.setParcelaID(t.getParcelaID());
        p.setNaziv(t.getNaziv());
        p.setLokacija(t.getLokacija());
        p.setPovrsina(t.getPovrsina());
        return p;
    }

}
