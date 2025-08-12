
package com.chefswar.domain;
import com.chefswar.domain.enums.Role;
public class RestaurantOwner extends User {
    public RestaurantOwner(String id, String name) { super(id, name, Role.RESTAURANT_OWNER); }
}
