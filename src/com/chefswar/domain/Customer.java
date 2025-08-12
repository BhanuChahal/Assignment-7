
package com.chefswar.domain;
import com.chefswar.domain.enums.Role;
public class Customer extends User {
    public Customer(String id, String name) { super(id, name, Role.CUSTOMER); }
}
