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
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.ParcelaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.service.ParcelaService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/parcele")
public class ParcelaController {

    private final ParcelaService parcelaService;

    public ParcelaController(ParcelaService parcelaService) {
        this.parcelaService = parcelaService;
    }

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping
    @Operation(summary = "Vrati sve Parcela entitete.")
    @ApiResponse(responseCode = "200", content = {
        @Content(schema = @Schema(implementation = ParcelaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<List<ParcelaDto>> getAllParcele() {
        return new ResponseEntity<>(parcelaService.findAll(), HttpStatus.OK);
    }

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ParcelaDto> getById(
            @NotNull(message = "Ne sme biti null.")
            @PathVariable(value = "id") Long id) {
        try {
            return new ResponseEntity<>(parcelaService.findById(id), HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Parcela nije pronađena");
        }
    }

    @PreAuthorize("hasAuthority('WRITE')")
    @PostMapping
    @Operation(summary = "Kreiranje Parcela entiteta.")
    @ApiResponse(responseCode = "201", content = {
        @Content(schema = @Schema(implementation = ParcelaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<ParcelaDto> addParcela(@Valid @RequestBody @NotNull ParcelaDto parcelaDto) {
        try {
            ParcelaDto saved = parcelaService.create(parcelaDto);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Greska prilikom kreiranja parcele");
        }
    }

    @PreAuthorize("hasAuthority('DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteParcela(@PathVariable(value = "id") Long id) {
        try {
            parcelaService.deleteById(id);
            return new ResponseEntity<>("Parcela je obrisana.", HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>("Sistem ne može da obriše parcelu", HttpStatus.NOT_FOUND);
        }
    }

    @PreAuthorize("hasAuthority('EDIT')")
    @PutMapping("/{id}")
    @Operation(summary = "Azuriranje postojeceg Parcela entiteta.")
    @ApiResponse(responseCode = "200", content = {
        @Content(schema = @Schema(implementation = ParcelaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<ParcelaDto> updateParcela(@PathVariable Long id,
            @Valid @RequestBody ParcelaDto parcelaDto) {
        try {
            parcelaDto.setParcelaID(id); // osiguravamo da se azurira pravi entitet
            ParcelaDto updated = parcelaService.update(parcelaDto);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Greska prilikom azuriranja parcele");
        }
    }

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping("/search")
    @Operation(summary = "Pretraga parcela po nazivu.")
    public ResponseEntity<List<ParcelaDto>> findParcele(@RequestParam String value) {
        try {
            List<ParcelaDto> rezultati = parcelaService.findByValue(value);
            return new ResponseEntity<>(rezultati, HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Greška prilikom pretrage parcela");
        }
    }
}
