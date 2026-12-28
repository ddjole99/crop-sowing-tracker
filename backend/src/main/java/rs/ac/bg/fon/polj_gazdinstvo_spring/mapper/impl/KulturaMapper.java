package rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl;

import org.springframework.stereotype.Component;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.KulturaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Kultura;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.DtoEntityMapper;

@Component
public class KulturaMapper implements DtoEntityMapper<KulturaDto, Kultura> {

    @Override
    public KulturaDto toDto(Kultura e) {
        if (e == null) {
            return null;
        }
        return new KulturaDto(e.getKulturaID(), e.getNaziv(), e.getSorta());
    }

    @Override
    public Kultura toEntity(KulturaDto t) {
        if (t == null) {
            return null;
        }
        Kultura k = new Kultura();
        k.setKulturaID(t.getKulturaID());
        k.setNaziv(t.getNaziv());
        k.setSorta(t.getSorta());
        return k;
    }

}
