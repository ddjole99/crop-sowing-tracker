package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import java.util.EnumSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RoleTest {

    @Test
    void adminHasAllPermissions() {
        assertEquals(EnumSet.allOf(Permission.class), Role.ADMIN.getPermissions());
    }

    @Test
    void viewerCanOnlyRead() {
        assertEquals(Set.of(Permission.READ), Role.VIEWER.getPermissions());
    }
}
