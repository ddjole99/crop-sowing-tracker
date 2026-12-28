package rs.ac.bg.fon.polj_gazdinstvo_spring.service;

import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AdministratorRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.SetvaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.StavkaSetveDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Aktivnost;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Kultura;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Parcela;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Setva;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Status;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.StavkaSetve;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl.SetvaMapper;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.SetvaRepository;

@Service
public class SetvaService {

    private final SetvaRepository setvaRepository;
    private final SetvaMapper setvaMapper;
    private final AdministratorRepository administratorRepository;

    @Autowired
    public SetvaService(SetvaRepository setvaRepository, SetvaMapper setvaMapper,
            AdministratorRepository administratorRepository) {
        this.setvaRepository = setvaRepository;
        this.setvaMapper = setvaMapper;
        this.administratorRepository = administratorRepository;
    }

    public List<SetvaDto> findAll() {
        return setvaRepository.findAll().stream().map(setvaMapper::toDto).collect(Collectors.toList());
    }

    public SetvaDto findById(Long id) throws Exception {
        Setva setva = setvaRepository.findById(id);
        SetvaDto dto = setvaMapper.toDto(setva);

        
        List<StavkaSetveDto> stavkeDto = new ArrayList<>();
        if (setva.getStavke() != null) {
            for (StavkaSetve s : setva.getStavke()) {
                StavkaSetveDto sdto = new StavkaSetveDto();
                sdto.setRb(s.getRb());
                sdto.setCena(s.getCena());
                sdto.setDatum(s.getDatum());
                sdto.setNaziv(s.getNaziv());
                sdto.setSetvaID(setva.getSetvaID());
                if (s.getAktivnost() != null) {
                    sdto.setAktivnostID(s.getAktivnost().getAktivnostID());
                }
                stavkeDto.add(sdto);
            }
        }

        dto.setStavke(stavkeDto);
        return dto;
    }

    @Transactional
    public SetvaDto create(SetvaDto dto, String username) {
        if (dto.getParcelaID() == null) {
            throw new IllegalArgumentException("Parcela ID je obavezna");
        }
        if (dto.getKulturaID() == null) {
            throw new IllegalArgumentException("Kultura ID je obavezna");
        }
        if (dto.getDatumPocetka() == null) {
            throw new IllegalArgumentException("Datum početka je obavezan");
        }

        Setva s = new Setva();
        s.setDatumPocetka(dto.getDatumPocetka());
        s.setDatumZavrsetka(dto.getDatumZavrsetka());
        s.setStatus(dto.getStatus() != null ? dto.getStatus() : Status.PLANIRANA);

        s.setAdministrator(administratorRepository.findByUsername(username));
        s.setParcela(new Parcela(dto.getParcelaID()));
        s.setKultura(new Kultura(dto.getKulturaID()));

        if (dto.getStavke() != null && !dto.getStavke().isEmpty()) {
            for (StavkaSetveDto sdto : dto.getStavke()) {
                StavkaSetve st = new StavkaSetve();
                st.setCena(sdto.getCena());
                st.setDatum(sdto.getDatum());
                st.setNaziv(sdto.getNaziv());
                if (sdto.getAktivnostID() != null) {
                    st.setAktivnost(new Aktivnost(sdto.getAktivnostID()));
                }
                st.setSetva(s);
                s.getStavke().add(st);
            }
        }

        setvaRepository.save(s);
        return setvaMapper.toDto(s);
    }

    @Transactional
    public SetvaDto update(Long id, SetvaDto dto) throws Exception {

        Setva existing = setvaRepository.findById(id);
        if (existing == null) {
            throw new Exception("Setva sa ID " + id + " nije pronađena.");
        }

        Setva updated = setvaMapper.toEntity(dto);
        updated.setSetvaID(id);
        updated.setAdministrator(existing.getAdministrator()); // vlasnik se ne menja izmenom

        if (updated.getStavke() == null) {
            updated.setStavke(new ArrayList<>());
        }

        updated.getStavke().forEach(st -> st.setSetva(updated));

        setvaRepository.save(updated);
        return setvaMapper.toDto(updated);
    }

    @Transactional
    public void deleteById(Long id) {
        setvaRepository.deleteById(id);
    }
}
