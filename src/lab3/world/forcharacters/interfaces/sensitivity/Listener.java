package lab3.world.forcharacters.interfaces.sensitivity;

import lab3.world.forcharacters.enums.Gender;
import lab3.world.forcharacters.enums.Status;
import lab3.world.forcharacters.interfaces.sensitivity.events.AbstractEvent;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface Listener {

    void hear(AbstractEvent eventHear);

    List<AbstractEvent> getHeardForAllTime();

    Set<AbstractEvent> getHeardNow();

    void breakHeard(Noticeable audible);

    boolean hasHeardForAllTime(String name,
                               Gender gender);

    boolean hasHeardForAllTime(Noticeable audible,
                               Collection<Status> statuses);

    boolean hasHeardNow(String name,
                        Gender gender);

}
