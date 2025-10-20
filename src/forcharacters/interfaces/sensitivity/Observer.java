package forcharacters.interfaces.sensitivity;

import forcharacters.enums.Status;
import forcharacters.interfaces.sensitivity.events.EventSeen;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface Observer {

    void see(EventSeen eventSeen);

    default void see(Collection<EventSeen> eventSeens) {
        eventSeens.forEach(this::see);
    }

    List<EventSeen> getSeenForAllTime();

    Set<EventSeen> getSeenNow();

    // TODO Можно выкидывать исключение, если нет такого перса в множестве
    void breakSeen(Noticeable target);

    default void breakSeen(Collection<Noticeable> targets) {
        targets.forEach(this::breakSeen);
    }

    boolean hasSeenForAllTime(Noticeable target,
                              Collection<Status> statuses);

    boolean hasSeenNow(Noticeable target,
                       Collection<Status> statuses);

}
