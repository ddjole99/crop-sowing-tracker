package rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public enum Role {
    VIEWER(EnumSet.of(Permission.READ)),
    ADMIN(EnumSet.allOf(Permission.class));

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = Collections.unmodifiableSet(permissions);
    }

    public Set<Permission> getPermissions() {
        return permissions;
    }
}
