package rs.ac.bg.fon.polj_gazdinstvo_spring.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import rs.ac.bg.fon.polj_gazdinstvo_spring.config.SecurityConfig;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Role;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AdministratorRepository;
import rs.ac.bg.fon.polj_gazdinstvo_spring.security.AppUserDetailsService;
import rs.ac.bg.fon.polj_gazdinstvo_spring.security.JwtService;
import rs.ac.bg.fon.polj_gazdinstvo_spring.service.KulturaService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Proverava ceo put: token -> rola iz baze -> permisije -> @PreAuthorize.
 */
@WebMvcTest(KulturaController.class)
@Import({SecurityConfig.class, AppUserDetailsService.class})
class KulturaSecurityTest {

    private static final String BODY = "{\"naziv\":\"Psenica\",\"sorta\":\"NS 40\"}";

    @Autowired
    private MockMvc mvc;

    @MockBean
    private KulturaService kulturaService;
    @MockBean
    private AdministratorRepository administratorRepository;
    @MockBean
    private JwtService jwtService;

    private void logInAs(Role role) {
        Administrator user = new Administrator();
        user.setUsername("ana");
        user.setPasswordHash("x");
        user.setRole(role);
        user.setEnabled(true);

        when(administratorRepository.findByUsername("ana")).thenReturn(user);
        when(jwtService.extractUserName("token")).thenReturn("ana");
        when(jwtService.isValid(eq("token"), any())).thenReturn(true);
    }

    private ResultActions send(MockHttpServletRequestBuilder request) throws Exception {
        return mvc.perform(request
                .header(HttpHeaders.AUTHORIZATION, "Bearer token")
                .contentType(MediaType.APPLICATION_JSON)
                .content(BODY));
    }

    @Test
    void viewerCanRead() throws Exception {
        logInAs(Role.VIEWER);

        send(get("/api/kulture")).andExpect(status().isOk());
    }

    @Test
    void viewerCannotChangeAnything() throws Exception {
        logInAs(Role.VIEWER);

        send(post("/api/kulture"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.message").value("Nemate dozvolu za ovu akciju."));
        send(put("/api/kulture/1")).andExpect(status().isForbidden());
        send(delete("/api/kulture/1")).andExpect(status().isForbidden());

        verifyNoInteractions(kulturaService);
    }

    @Test
    void adminCanChange() throws Exception {
        logInAs(Role.ADMIN);

        send(post("/api/kulture")).andExpect(status().isCreated());
        send(put("/api/kulture/1")).andExpect(status().isOk());
        send(delete("/api/kulture/1")).andExpect(status().isOk());
    }

    @Test
    void requestWithoutTokenIsRejected() throws Exception {
        mvc.perform(get("/api/kulture")).andExpect(status().isUnauthorized());
    }
}
