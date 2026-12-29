package rs.ac.bg.fon.polj_gazdinstvo_spring.GlobalExceptionHandler;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.client.RestClientException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.mail.MailException;
import org.springframework.http.HttpStatusCode;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ⭐ Standardne validacije (npr. @NotBlank, @Size)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    // ⭐ Nova validacija za Spring Boot 3 (HandlerMethodValidationException)
    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<Map<String, String>> handleHandlerMethodValidation(HandlerMethodValidationException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getAllErrors().forEach(err -> {
            String fieldName = "unknownField";

            if (err instanceof FieldError) {
                fieldName = ((FieldError) err).getField();
            } else if (err instanceof ObjectError) {
                fieldName = ((ObjectError) err).getObjectName();
            }

            errors.put(fieldName, err.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> handleResponseStatus(ResponseStatusException ex) {
        return message(ex.getStatusCode(), ex.getReason());
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<Map<String, String>> handleDisabled(DisabledException ex) {
        return message(HttpStatus.FORBIDDEN, "Nalog nije potvrđen. Proverite email.");
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, String>> handleBadCredentials(BadCredentialsException ex) {
        return message(HttpStatus.UNAUTHORIZED, "Pogrešno korisničko ime ili lozinka.");
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, String>> handleAccessDenied(AccessDeniedException ex) {
        return message(HttpStatus.FORBIDDEN, "Nemate dozvolu za ovu akciju.");
    }

    @ExceptionHandler(MailException.class)
    public ResponseEntity<Map<String, String>> handleMail(MailException ex) {
        return message(HttpStatus.SERVICE_UNAVAILABLE, "Slanje mejla nije uspelo. Pokušajte ponovo.");
    }

    @ExceptionHandler(RestClientException.class)
    public ResponseEntity<Map<String, String>> handleExternalApi(RestClientException ex) {
        return message(HttpStatus.BAD_GATEWAY, "Vremenska prognoza trenutno nije dostupna.");
    }

    private ResponseEntity<Map<String, String>> message(HttpStatusCode status, String text) {
        return ResponseEntity.status(status).body(Map.of("message", text == null ? "" : text));
    }
}
