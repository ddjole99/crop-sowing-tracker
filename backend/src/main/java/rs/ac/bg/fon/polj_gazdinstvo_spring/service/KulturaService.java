package rs.ac.bg.fon.polj_gazdinstvo_spring.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.KulturaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Kultura;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl.KulturaMapper;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.KulturaRepository;

@Service
public class KulturaService {

    private final KulturaRepository kulturaRepository;
    private final KulturaMapper kulturaMapper;

    @Autowired
    public KulturaService(KulturaRepository kulturaRepository, KulturaMapper kulturaMapper) {
        this.kulturaRepository = kulturaRepository;
        this.kulturaMapper = kulturaMapper;
    }

    public List<KulturaDto> findAll() {
        return kulturaRepository.findAll().stream().map(kulturaMapper::toDto).collect(Collectors.toList());
    }

    public KulturaDto findById(Long id) throws Exception {
        return kulturaMapper.toDto(kulturaRepository.findById(id));
    }

    @Transactional
    public KulturaDto create(KulturaDto dto) {
        Kultura kultura = kulturaMapper.toEntity(dto);
        kulturaRepository.save(kultura);
        return kulturaMapper.toDto(kultura);
    }

    @Transactional
    public void deleteById(Long id) {
        kulturaRepository.deleteById(id);
    }

    @Transactional
    public KulturaDto update(KulturaDto dto) {
        Kultura updated = kulturaMapper.toEntity(dto);
        kulturaRepository.save(updated);

        return kulturaMapper.toDto(updated);
    }
    
    @Transactional
    public List<KulturaDto> findByValue(String value) {
    return kulturaRepository.findByValue(value).stream()
            .map(kulturaMapper::toDto)
            .collect(Collectors.toList());
}
}
