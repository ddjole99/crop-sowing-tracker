package rs.ac.bg.fon.polj_gazdinstvo_spring.mapper;

import org.junit.jupiter.api.Test;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.KulturaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Kultura;
import rs.ac.bg.fon.polj_gazdinstvo_spring.mapper.impl.KulturaMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KulturaMapperTest {

    private final KulturaMapper mapper = new KulturaMapper();

    @Test
    void keepsAllFieldsInBothDirections() {
        KulturaDto dto = mapper.toDto(new Kultura(7L, "Kukuruz", "ZP 555"));
        Kultura entity = mapper.toEntity(dto);

        assertEquals(7L, entity.getKulturaID());
        assertEquals("Kukuruz", entity.getNaziv());
        assertEquals("ZP 555", entity.getSorta());
    }
}
