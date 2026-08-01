package dev.pridankish.studybuddyapigateway.entity;

import java.util.HashSet;
import java.util.Set;

public enum Role {
    ADMIN(Set.of(Permissions.READ, Permissions.WRITE, Permissions.UPDATE, Permissions.DELETE)),
    USER(Set.of(Permissions.READ));

    private final Set<Permissions> permissions = new HashSet<>();

    Role(Set<Permissions> permissions) {
        this.permissions.addAll(permissions);
    }

    public Set<Permissions> getPermissions() {
        return permissions;
    }
}
