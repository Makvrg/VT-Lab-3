package world.forcharacters.interfaces.sensitivity;

import world.forcharacters.enums.Gender;
import world.forcharacters.enums.Status;
import world.forcharacters.interfaces.sensitivity.events.AbstractEvent;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface Listener {

    void hear(AbstractEvent eventHear);

    default void hear(Collection<AbstractEvent> eventHears) {
        eventHears.forEach(this::hear);
    }

    List<AbstractEvent> getHeardForAllTime();

    Set<AbstractEvent> getHeardNow();

    // TODO Можно выкидывать исключение, если нет такого перса в множестве
    void breakHeard(Noticeable audible);

    default void breakHeard(Collection<Noticeable> audibles) {
        audibles.forEach(this::breakHeard);
    }

    boolean hasHeardForAllTime(Noticeable audible,
                               Collection<Status> statuses);

    boolean hasHeardForAllTime(String name,
                               Gender gender);

    boolean hasHeardNow(Noticeable audible,
                        Collection<Status> statuses);

    boolean hasHeardNow(String name,
                        Gender gender);

}
