
package com.chefswar.domain;
import com.chefswar.domain.enums.Role;
public class SystemAdmin extends User {
    public SystemAdmin(String id, String name) { super(id, name, Role.SYSTEM_ADMIN); }
}
