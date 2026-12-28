package rs.ac.bg.fon.polj_gazdinstvo_spring.security;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JwtServiceTest {

    private static final String SECRET = "test-secret-with-at-least-32-characters";

    private final UserDetails ana = new User("ana", "x", List.of());
    private final UserDetails marko = new User("marko", "x", List.of());

    private JwtService service(String secret, long expirationMs) {
        JwtService service = new JwtService();
        ReflectionTestUtils.setField(service, "secret", secret);
        ReflectionTestUtils.setField(service, "expirationMs", expirationMs);
        return service;
    }

    @Test
    void validTokenBelongsToItsUser() {
        JwtService jwt = service(SECRET, 60_000);
        String token = jwt.generate(ana, Map.of("role", "VIEWER"));

        assertEquals("ana", jwt.extractUserName(token));
        assertTrue(jwt.isValid(token, ana));
    }

    @Test
    void tokenIsRejectedForAnotherUser() {
        JwtService jwt = service(SECRET, 60_000);
        assertFalse(jwt.isValid(jwt.generate(ana, Map.of()), marko));
    }

    @Test
    void expiredTokenIsRejected() {
        JwtService jwt = service(SECRET, -60_000);
        assertFalse(jwt.isValid(jwt.generate(ana, Map.of()), ana));
    }

    @Test
    void tokenSignedWithAnotherSecretIsRejected() {
        String foreign = service("another-secret-with-at-least-32-chars", 60_000).generate(ana, Map.of());
        assertFalse(service(SECRET, 60_000).isValid(foreign, ana));
    }
}
