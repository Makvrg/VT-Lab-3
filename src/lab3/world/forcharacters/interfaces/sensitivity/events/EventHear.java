package lab3.world.forcharacters.interfaces.sensitivity.events;

import lab3.world.forcharacters.enums.Status;
import lab3.world.forcharacters.interfaces.sensitivity.Noticeable;

import java.util.Collection;
import java.util.Collections;

public class EventHear extends AbstractEvent {

    public EventHear(Noticeable audible, Collection<Status> properties) {
        super(audible, properties, Status.getHearStatuses());
    }

    public EventHear(Noticeable audible) {
        this(audible, Collections.emptySet());
    }

    @Override
    public String toString() {
        return "EventHear{" +
                super.toString() +
                "}";
    }

}
