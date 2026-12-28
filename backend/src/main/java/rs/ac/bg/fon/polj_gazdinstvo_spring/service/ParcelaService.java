package rs.ac.bg.fon.polj_gazdinstvo_spring.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.ParcelaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Parcela;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl.ParcelaMapper;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.ParcelaRepository;

@Service
public class ParcelaService {

    private final ParcelaRepository parcelaRepository;
    private final ParcelaMapper parcelaMapper;

    @Autowired
    public ParcelaService(ParcelaRepository parcelaRepository, ParcelaMapper parcelaMapper) {
        this.parcelaRepository = parcelaRepository;
        this.parcelaMapper = parcelaMapper;
    }

    public List<ParcelaDto> findAll() {
        return parcelaRepository.findAll().stream().map(parcelaMapper::toDto).collect(Collectors.toList());
    }

    public ParcelaDto findById(Long id) throws Exception {
        return parcelaMapper.toDto(parcelaRepository.findById(id));
    }

    @Transactional
    public ParcelaDto create(ParcelaDto dto) {
        Parcela parcela = parcelaMapper.toEntity(dto);
        parcelaRepository.save(parcela);
        return parcelaMapper.toDto(parcela);
    }

    @Transactional
    public void deleteById(Long id) {
        parcelaRepository.deleteById(id);
    }

    @Transactional
    public ParcelaDto update(ParcelaDto dto) {
        Parcela updated = parcelaMapper.toEntity(dto);
        parcelaRepository.save(updated);

        return parcelaMapper.toDto(updated);
    }

    public List<ParcelaDto> findByValue(String value) {
        return parcelaRepository.findByValue(value).stream()
                .map(parcelaMapper::toDto)
                .collect(Collectors.toList());
    }
}
