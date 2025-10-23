package world.forcharacters.interfaces.sensitivity;

import world.forcharacters.enums.Gender;
import world.forcharacters.enums.Status;
import world.forcharacters.interfaces.sensitivity.events.AbstractEvent;

import java.util.Collection;
import java.util.List;
import java.util.Set;

public interface Observer {

    void see(AbstractEvent eventSeen);

    default void see(Collection<AbstractEvent> eventSeens) {
        eventSeens.forEach(this::see);
    }

    List<AbstractEvent> getSeenForAllTime();

    Set<AbstractEvent> getSeenNow();

    // TODO Можно выкидывать исключение, если нет такого перса в множестве
    void breakSeen(Noticeable target);

    default void breakSeen(Collection<Noticeable> targets) {
        targets.forEach(this::breakSeen);
    }

    boolean hasSeenForAllTime(Noticeable target,
                              Collection<Status> statuses);

    boolean hasSeenForAllTime(String name,
                              Gender gender);

    boolean hasSeenNow(Noticeable target,
                       Collection<Status> statuses);

    boolean hasSeenNow(String name,
                       Gender gender);

}
