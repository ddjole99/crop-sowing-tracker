package rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.StavkaSetveDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Aktivnost;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Setva;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.StavkaSetve;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.DtoEntityMapper;

@Component
public class StavkaSetveMapper implements DtoEntityMapper<StavkaSetveDto, StavkaSetve> {

    @Override
    public StavkaSetveDto toDto(StavkaSetve e) {
        if (e == null) {
            return null;
        }
        StavkaSetveDto dto = new StavkaSetveDto();
        dto.setRb(e.getRb());
        dto.setCena(e.getCena());
        dto.setDatum(e.getDatum());
        dto.setNaziv(e.getNaziv());
        dto.setSetvaID(e.getSetva() != null ? e.getSetva().getSetvaID() : null);
        dto.setAktivnostID(e.getAktivnost() != null ? e.getAktivnost().getAktivnostID() : null);
        
        return dto;
    }

    @Override
    public StavkaSetve toEntity(StavkaSetveDto t) {
        if (t == null) {
            return null;
        }
        StavkaSetve s = new StavkaSetve();
        s.setRb(t.getRb());
        s.setCena(t.getCena());
        s.setDatum(t.getDatum());
        s.setNaziv(t.getNaziv());
        if (t.getSetvaID() != null) {
            s.setSetva(new Setva(t.getSetvaID()));
        }
        if (t.getAktivnostID() != null) {
            s.setAktivnost(new Aktivnost(t.getAktivnostID()));
        }
        return s;
    }

    public List<StavkaSetveDto> toDtoList(List<StavkaSetve> entities) {
        if (entities == null) {
            return new ArrayList<>();
        }
        return entities.stream().map(this::toDto).toList();
    }

    public List<StavkaSetve> toEntityList(List<StavkaSetveDto> dtos) {
        if (dtos == null) {
            return new ArrayList<>();
        }
        return dtos.stream().map(this::toEntity).toList();
    }
}
