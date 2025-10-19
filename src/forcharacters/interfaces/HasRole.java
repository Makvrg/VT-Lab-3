package forcharacters.interfaces;

import forcharacters.enums.Role;

import java.util.List;

public interface HasRole {

    List<Role> getRoles();

    boolean hasRole(Role role);

}
