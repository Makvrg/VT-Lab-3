package lab3.world.forcharacters.interfaces.sensitivity.events;

import lab3.world.WorldObject;
import lab3.world.forcharacters.enums.Status;
import lab3.world.forcharacters.interfaces.sensitivity.Listener;
import lab3.world.forcharacters.interfaces.sensitivity.Noticeable;
import lab3.world.forcharacters.interfaces.sensitivity.Observer;

import java.util.Collection;
import java.util.Objects;
import java.util.Set;

public abstract class AbstractEvent {

    private final Noticeable source;
    private final Set<Status> properties;

    public AbstractEvent(Noticeable source,
                         Collection<Status> properties,
                         Set<Status> permittedStatuses) {
        if (source != null) {
            this.source = source;
        } else {
            this.source = getEmptyNoticeableSingleton();
        }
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


    public static EmptyNoticeableSingleton getEmptyNoticeableSingleton() {
        return EmptyNoticeableSingleton.getSingleton();
    }


    @Override
    public String toString() {
        return "AbstractEvent{"
                + "source=" + ((WorldObject) source).getName()
                + ", properties=" + properties
                + '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        AbstractEvent event = (AbstractEvent) object;
        return Objects.equals(
                    ((WorldObject) source).getName(),
                    ((WorldObject) event.source).getName())
                && Objects.equals(properties, event.properties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(((WorldObject) source).getName(), properties);
    }


    public static class EmptyNoticeableSingleton extends WorldObject implements Noticeable {

        private static final EmptyNoticeableSingleton SINGLETON =
                new EmptyNoticeableSingleton("Неопознанное");

        private EmptyNoticeableSingleton(String name) {
            super(name);
        }
        public static EmptyNoticeableSingleton getSingleton() {
            return SINGLETON;
        }
        @Override
        public void beSeen(Observer observer) {

        }
        @Override
        public void beHear(Listener listener) {

        }

        @Override
        public String toString() {
            return "EmptyNoticeableSingleton{"
                    + super.toString()
                    + "}";
        }
    }

}
