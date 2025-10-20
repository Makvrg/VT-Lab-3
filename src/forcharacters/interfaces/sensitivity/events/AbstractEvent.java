package forcharacters.interfaces.sensitivity.events;

import forcharacters.enums.Status;
import forcharacters.interfaces.sensitivity.Noticeable;

import java.util.Collection;
import java.util.Set;

public abstract class AbstractEvent {

    private final Noticeable source;
    private final Set<Status> properties;

    public AbstractEvent(Noticeable source,
                         Collection<Status> properties,
                         Set<Status> permittedStatuses) {
        this.source = source;
        this.properties = Set.copyOf(
                properties.stream()
                          .filter(permittedStatuses::contains)
                          .toList()
        );
    }

    public Noticeable getSource() {
        return source;
    }

    public Set<Status> getProperties() {
        return properties;
    }

}
