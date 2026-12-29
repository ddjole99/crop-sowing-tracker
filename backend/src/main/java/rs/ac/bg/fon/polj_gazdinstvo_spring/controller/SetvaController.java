package rs.ac.bg.fon.polj_gazdinstvo_spring.controller;

import org.springframework.security.core.Authentication;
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
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.ParcelaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.SetvaDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.service.SetvaService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/setve")
public class SetvaController {

    private final SetvaService setvaService;

    public SetvaController(SetvaService setvaService) {
        this.setvaService = setvaService;
    }

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping
    @Operation(summary = "Vrati sve Setva entitete.")
    @ApiResponse(responseCode = "200", content = {
        @Content(schema = @Schema(implementation = SetvaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<List<SetvaDto>> getAllSetve() {
        return new ResponseEntity<>(setvaService.findAll(), HttpStatus.OK);
    }

    @PreAuthorize("hasAuthority('READ')")
    @GetMapping("/{id}")
    public ResponseEntity<SetvaDto> getByIdSetva(
            @NotNull(message = "Ne sme biti null.")
            @PathVariable(value = "id") Long id) {
        try {
            return new ResponseEntity<>(setvaService.findById(id), HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Setva nije pronađena");
        }
    }

    @PreAuthorize("hasAuthority('WRITE')")
    @PostMapping
    @Operation(summary = "Kreiranje Setva entiteta.")
    @ApiResponse(responseCode = "201", content = {
        @Content(schema = @Schema(implementation = SetvaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<SetvaDto> addSetva(@Valid @RequestBody @NotNull SetvaDto setvaDto,
            Authentication auth) {
        try {
            SetvaDto saved = setvaService.create(setvaDto, auth.getName());
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Greska prilikom kreiranja setve");
        }
    }

    @PreAuthorize("hasAuthority('DELETE')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable(value = "id") Long id) {
        try {
            setvaService.deleteById(id);
            return new ResponseEntity<>("Setva je uspesno obrisana", HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>("Setva ne postoji", HttpStatus.NOT_FOUND);
        }
    }

    @PreAuthorize("hasAuthority('EDIT')")
    @PutMapping("/{id}")
    @Operation(summary = "Azuriranje postojeceg Setva entiteta.")
    @ApiResponse(responseCode = "200", content = {
        @Content(schema = @Schema(implementation = SetvaDto.class), mediaType = "application/json")
    })
    public ResponseEntity<SetvaDto> updateSetva(@PathVariable Long id,
            @Valid @RequestBody SetvaDto setvaDto) {
        try {
            setvaDto.setSetvaID(id); // osiguravamo da se azurira pravi entitet
            SetvaDto updated = setvaService.update(id, setvaDto);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sistem ne može da izmeni setvu");
        }
    }
}
