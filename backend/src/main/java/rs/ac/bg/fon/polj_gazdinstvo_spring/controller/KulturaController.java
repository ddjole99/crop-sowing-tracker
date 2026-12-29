package rs.ac.bg.fon.polj_gazdinstvo_spring.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.KulturaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.ParcelaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.service.KulturaService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/kulture")
public class KulturaController {

    private final KulturaService kulturaService;

    public KulturaController(KulturaService kulturaService) {
        this.kulturaService = kulturaService;
    }

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping
    @Operation(summary = "Vrati sve Kultura entitete.")
    @ApiResponse(responseCode = "200", content = {
        @Content(schema = @Schema(implementation = KulturaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<List<KulturaDto>> getAllKulture() {
        return new ResponseEntity<>(kulturaService.findAll(), HttpStatus.OK);
    }

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping("/{id}")
    public ResponseEntity<KulturaDto> getById(
            @NotNull(message = "Ne sme biti null.")
            @PathVariable(value = "id") Long id) {
        try {
            return new ResponseEntity<>(kulturaService.findById(id), HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Kultura nije pronađena");
        }
    }

    @PreAuthorize("hasAuthority('WRITE')")
    @PostMapping
    @Operation(summary = "Kreiranje Kultura entiteta.")
    @ApiResponse(responseCode = "201", content = {
        @Content(schema = @Schema(implementation = KulturaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<KulturaDto> addKultura(@Valid @RequestBody @NotNull KulturaDto kulturaDto) {
        try {
            KulturaDto saved = kulturaService.create(kulturaDto);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sistem ne može da kreira novu kulturu");
        }
    }

    @PreAuthorize("hasAuthority('DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable(value = "id") Long id) {
        try {
            kulturaService.deleteById(id);
            return new ResponseEntity<>("Kultura je obrisana.", HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>("Sistem ne može da obrise kulturu", HttpStatus.NOT_FOUND);
        }
    }

    @PreAuthorize("hasAuthority('EDIT')")
    @PutMapping("/{id}")
    @Operation(summary = "Azuriranje postojeceg Kultura entiteta.")
    @ApiResponse(responseCode = "200", content = {
        @Content(schema = @Schema(implementation = KulturaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<KulturaDto> updateKultura(@PathVariable Long id,
            @Valid @RequestBody KulturaDto kulturaDto) {
        try {
            kulturaDto.setKulturaID(id); // osiguravamo da se azurira pravi entitet
            KulturaDto updated = kulturaService.update(kulturaDto);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Greska prilikom azuriranja kulture");
        }
    }

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping("/search")
    @Operation(summary = "Pretraga kultura po nazivu.")
    public ResponseEntity<List<KulturaDto>> findKulture(@RequestParam String value) {
        try {
            List<KulturaDto> rezultati = kulturaService.findByValue(value);
            return new ResponseEntity<>(rezultati, HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Greška prilikom pretrage kultura");
        }
    }
}
