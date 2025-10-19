package forcharacters.characters;

import forcharacters.enums.Status;
import forcharacters.interfaces.HasStatus;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public abstract class Entity implements HasStatus {

    private final String name;
    private Set<Status> statuses = new HashSet<>();

    public Entity(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Имя не должно быть пустым");
        }
        this.name = name;
    }

    public Entity(String name, List<Status> statuses) {
        this(name);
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

}
