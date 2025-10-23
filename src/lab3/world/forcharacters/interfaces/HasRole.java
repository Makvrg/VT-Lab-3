package lab3.world.forcharacters.interfaces;

import lab3.world.forcharacters.enums.Role;

import java.util.Set;

public interface HasRole {

    Set<Role> getRoles();

    boolean hasRole(Role role);

}
