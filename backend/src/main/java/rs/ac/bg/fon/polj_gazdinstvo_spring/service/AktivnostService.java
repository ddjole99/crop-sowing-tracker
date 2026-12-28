package rs.ac.bg.fon.polj_gazdinstvo_spring.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.AktivnostDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Aktivnost;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl.AktivnostMapper;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AktivnostRepository;

@Service
public class AktivnostService {

    private final AktivnostMapper aktivnostMapper;
    private final AktivnostRepository aktivnostRepository;

    @Autowired
    public AktivnostService(AktivnostMapper aktivnostMapper, AktivnostRepository aktivnostRepository) {
        this.aktivnostMapper = aktivnostMapper;
        this.aktivnostRepository = aktivnostRepository;
    }

    public List<AktivnostDto> findAll() {
        return aktivnostRepository.findAll().stream().map(aktivnostMapper::toDto).collect(Collectors.toList());
    }

    public AktivnostDto findById(Long id) throws Exception {
        return aktivnostMapper.toDto(aktivnostRepository.findById(id));
    }

    @Transactional
    public AktivnostDto create(AktivnostDto dto) {
        Aktivnost aktivnost = aktivnostMapper.toEntity(dto);
        aktivnostRepository.save(aktivnost);
        return aktivnostMapper.toDto(aktivnost);
    }

    @Transactional
    public void deleteById(Long id) {
        aktivnostRepository.deleteById(id);
    }

    @Transactional
    public AktivnostDto update(AktivnostDto dto) {
        Aktivnost updated = aktivnostMapper.toEntity(dto);
        aktivnostRepository.save(updated);

        return aktivnostMapper.toDto(updated);
    }
}
