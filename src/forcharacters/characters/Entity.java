package forcharacters.characters;

import forcharacters.enums.Status;
import forcharacters.interfaces.HasStatus;
import forcharacters.interfaces.sensitivity.Listener;
import forcharacters.interfaces.sensitivity.Noticeable;
import forcharacters.interfaces.sensitivity.Observer;
import forcharacters.interfaces.sensitivity.events.EventHear;
import forcharacters.interfaces.sensitivity.events.EventSeen;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public abstract class Entity implements HasStatus, Noticeable {

    private final String name;
    private Set<Status> statuses = new HashSet<>();

    public Entity(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Имя не должно быть пустым");
        }
        this.name = name;
    }

    public Entity(String name, Collection<Status> statuses) {
        this(name);
        boolean hasRuns = statuses.contains(Status.RUNS);
        boolean hasStands = statuses.contains(Status.STANDS_STILL);
        if ((hasRuns && hasStands) || (!hasRuns && !hasStands)) {
            throw new IllegalArgumentException("Существо должно либо бежать, либо стоять");
        }  // TODO
        this.statuses.addAll(statuses);
    }

    public String getName() {
        return name;
    }


    @Override
    public Set<Status> getStatuses() {
        return Set.copyOf(statuses);
    }

    @Override
    public boolean hasStatus(Status status) {
        return statuses.contains(status);
    }

    @Override
    public void addStatus(Status status) {
        statuses.add(status);
    }

    @Override
    public void removeStatus(Status status) {
        statuses.remove(status);
    }


    @Override
    public void beSeen(Observer observer) {
        observer.see(new EventSeen(this, getStatuses()));
    }


    @Override
    public void beHear(Listener listener) {
        listener.hear(new EventHear(this, getStatuses()));
    }

}
