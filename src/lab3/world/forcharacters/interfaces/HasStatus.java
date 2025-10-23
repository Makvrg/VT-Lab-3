package lab3.world.forcharacters.interfaces;

import lab3.world.forcharacters.enums.Status;

import java.util.Set;

public interface HasStatus {

    Set<Status> getStatuses();

    boolean hasStatus(Status status);

    void addStatus(Status status);

    void removeStatus(Status status);

}
