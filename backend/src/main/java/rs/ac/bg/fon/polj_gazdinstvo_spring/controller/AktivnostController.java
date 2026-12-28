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
import rs.ac.bg.fon.polj_gazdinstvo_spring.dto.impl.AktivnostDto;
import rs.ac.bg.fon.polj_gazdinstvo_spring.service.AktivnostService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/aktivnost")
public class AktivnostController {

    private final AktivnostService aktivnostService;

    public AktivnostController(AktivnostService aktivnostService) {
        this.aktivnostService = aktivnostService;
    }

    @GetMapping
    @Operation(summary = "Vrati sve Aktivnost entitete.")
    @ApiResponse(responseCode = "200", content = {
        @Content(schema = @Schema(implementation = AktivnostDto.class), mediaType = "application/json")
    })
    public ResponseEntity<List<AktivnostDto>> getAllAktivnosti() {
        return new ResponseEntity<>(aktivnostService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AktivnostDto> getById(
            @NotNull(message = "Ne sme biti null.")
            @PathVariable(value = "id") Long id) {
        try {
            return new ResponseEntity<>(aktivnostService.findById(id), HttpStatus.OK);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Aktivnost nije pronađena");
        }
    }

    
}
