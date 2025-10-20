package forcharacters.interfaces.sensitivity.events;

import forcharacters.enums.Status;
import forcharacters.interfaces.sensitivity.Noticeable;

import java.util.Collection;
import java.util.Collections;

public class EventSeen extends AbstractEvent {

    public EventSeen(Noticeable target, Collection<Status> properties) {
        super(target, properties, Status.getSeenStatuses());
    }

    public EventSeen(Noticeable target) {
        this(target, Collections.emptySet());
    }

}
