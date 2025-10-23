package lab3.world.forcharacters.characters;

import lab3.world.WorldObject;
import lab3.world.forcharacters.enums.FamilyTies;
import lab3.world.forcharacters.enums.Gender;
import lab3.world.forcharacters.enums.Status;
import lab3.world.forcharacters.interfaces.Connected;
import lab3.world.forcharacters.interfaces.HasStatus;
import lab3.world.forcharacters.interfaces.sensitivity.Listener;
import lab3.world.forcharacters.interfaces.sensitivity.Noticeable;
import lab3.world.forcharacters.interfaces.sensitivity.Observer;
import lab3.world.forcharacters.interfaces.sensitivity.events.EventHear;
import lab3.world.forcharacters.interfaces.sensitivity.events.EventSeen;

import java.util.*;

public abstract class Entity extends WorldObject implements HasStatus,
                                                            Noticeable,
                                                            Connected {

    private final Gender gender;
    private final List<FamilyTies> familyTies = new ArrayList<>();
    private Set<Status> statuses = new HashSet<>();

    protected Entity(String name,
                     Gender gender,
                     Collection<FamilyTies> familyTies,
                     Collection<Status> statuses) {
        super(name);
        if (gender == null) {
            throw new IllegalArgumentException("У персонажа должен быть гендер");
        }
        this.gender = gender;
        this.familyTies.addAll(familyTies);
        boolean hasRuns = statuses.contains(Status.RUNS);
        boolean hasStands = statuses.contains(Status.STANDS_STILL);
        if ((hasRuns && hasStands) || (!hasRuns && !hasStands)) {
            throw new IllegalArgumentException("Существо должно либо бежать, либо стоять");
        }
        this.statuses.addAll(statuses);
    }

    public Gender getGender() {
        return gender;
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
        listener.hear(new EventHear(null, getStatuses()));
    }


    @Override
    public List<FamilyTies> getFamilyTies() {
        return List.copyOf(familyTies);
    }


    @Override
    public String toString() {
        return "Entity{" +
                super.toString() +
                "gender=" + gender +
                ", familyTies=" + familyTies +
                ", statuses=" + statuses +
                '}';
    }

}
