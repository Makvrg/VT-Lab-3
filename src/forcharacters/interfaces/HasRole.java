package forcharacters.interfaces;

import forcharacters.enums.Role;

import java.util.Set;

public interface HasRole {

    Set<Role> getRoles();

    boolean hasRole(Role role);

}
