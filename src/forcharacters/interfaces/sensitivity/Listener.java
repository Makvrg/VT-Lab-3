package forcharacters.interfaces.sensitivity;

import forcharacters.enums.Status;
import forcharacters.interfaces.sensitivity.events.EventHear;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface Listener {

    void hear(EventHear eventHear);

    default void hear(Collection<EventHear> eventHears) {
        eventHears.forEach(this::hear);
    }

    List<EventHear> getHeardForAllTime();

    Set<EventHear> getHeardNow();

    // TODO Можно выкидывать исключение, если нет такого перса в множестве
    void breakHeard(Noticeable audible);

    default void breakHeard(Collection<Noticeable> audibles) {
        audibles.forEach(this::breakHeard);
    }

    boolean hasHeardForAllTime(Noticeable audible,
                               Collection<Status> statuses);

    boolean hasHeardNow(Noticeable audible,
                        Collection<Status> statuses);

}
