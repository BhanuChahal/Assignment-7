
package com.chefswar.domain;
import com.chefswar.domain.enums.Role;

public abstract class User {
    protected final String id;
    protected final String name;
    protected final Role role;

    protected User(String id, String name, Role role) {
        this.id = id; this.name = name; this.role = role;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public Role getRole() { return role; }
}
