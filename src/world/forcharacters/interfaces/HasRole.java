package world.forcharacters.interfaces;

import world.forcharacters.enums.Role;

import java.util.Set;

public interface HasRole {

    Set<Role> getRoles();

    boolean hasRole(Role role);

}
