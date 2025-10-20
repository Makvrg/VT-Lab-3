package forcharacters.characters;

import forcharacters.enums.Role;
import forcharacters.enums.Status;
import forcharacters.interfaces.Asking;
import forcharacters.interfaces.HasArms;
import forcharacters.interfaces.HasRole;
import forcharacters.interfaces.sensitivity.Listener;
import forcharacters.interfaces.sensitivity.Noticeable;
import forcharacters.interfaces.sensitivity.Observer;
import forcharacters.interfaces.sensitivity.events.AbstractEvent;
import forcharacters.interfaces.sensitivity.events.EventHear;
import forcharacters.interfaces.sensitivity.events.EventSeen;

import java.util.*;

public abstract class Humanoid extends Entity implements HasArms,
                                                         HasRole,
                                                         Listener,
                                                         Observer,
                                                         Asking {

    private int countOfStretchArms;
    private final Set<Role> roles;

    private List<EventHear> heardForAllTime = new ArrayList<>();
    private Set<EventHear> heardNow = new HashSet<>();

    private List<EventSeen> seenForAllTime = new ArrayList<>();
    private Set<EventSeen> seenNow = new HashSet<>();

    public Humanoid(HumanoidBuilder humanoidBuilder) {
        super(humanoidBuilder.name, humanoidBuilder.statuses);
        this.countOfStretchArms = humanoidBuilder.countOfStretchArms;
        this.roles = Set.copyOf(humanoidBuilder.roles);
        this.heardForAllTime.addAll(humanoidBuilder.heardForAllTime);
        this.heardNow.addAll(humanoidBuilder.heardNow);
        this.seenForAllTime.addAll(humanoidBuilder.seenForAllTime);
        this.seenNow.addAll(humanoidBuilder.seenNow);
    }

    @Override
    public int getCountOfStretchArms() {
        return countOfStretchArms;
    }

    @Override
    public void stretchArms() {
        if (countOfStretchArms != 0) {
            System.out.println(getName() + " снова вытянул руки по швам");
        } else {
            System.out.println(getName() + " вытянул руки по швам");
        }
        countOfStretchArms++;
    }


    @Override
    public Set<Role> getRoles() {
        return Set.copyOf(roles);
    }

    @Override
    public boolean hasRole(Role role) {
        return roles.contains(role);
    }


    @Override
    public void hear(EventHear eventHear) {
        heardForAllTime.add(eventHear);
        heardNow.add(eventHear);
        // TODO
    }

    @Override
    public List<EventHear> getHeardForAllTime() {
        return List.copyOf(heardForAllTime);
    }

    @Override
    public Set<EventHear> getHeardNow() {
        return Set.copyOf(heardNow);
    }

    @Override
    public void breakHeard(Noticeable audible) {
        for (EventHear eventHear : heardNow) {
            if (eventHear.getSource().equals(audible)) {
                heardNow.remove(eventHear);
                return;
            }
        }
    }

    private static <E extends AbstractEvent> boolean buildHasMethod(
            Noticeable noticeable,
            Collection<Status> statuses,
            Collection<E> collection) {

        boolean audibleIsNull = noticeable == null;
        boolean statusesIsNull = statuses == null;
        for (E event : collection) {
            if (audibleIsNull && statusesIsNull) {
                throw new IllegalArgumentException(
                        "Должно быть задано хотя бы одно условие");
            }
            if (audibleIsNull && event.getProperties().containsAll(statuses)) {
                return true;
            }
            if (statusesIsNull && event.getSource().equals(noticeable)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hasHeardForAllTime(Noticeable audible,
                                      Collection<Status> statuses) {
        return buildHasMethod(audible, statuses, heardForAllTime);
    }

    @Override
    public boolean hasHeardNow(Noticeable audible,
                               Collection<Status> statuses) {
        return buildHasMethod(audible, statuses, heardNow);
    }


    @Override
    public void see(EventSeen eventSeen) {
        seenForAllTime.add(eventSeen);
        seenNow.add(eventSeen);
        // TODO
    }

    @Override
    public List<EventSeen> getSeenForAllTime() {
        return List.copyOf(seenForAllTime);
    }

    @Override
    public Set<EventSeen> getSeenNow() {
        return Set.copyOf(seenNow);
    }

    @Override
    public void breakSeen(Noticeable target) {
        for (EventSeen eventSeen : seenNow) {
            if (eventSeen.getSource().equals(target)) {
                seenNow.remove(eventSeen);
                return;
            }
        }
    }

    @Override
    public boolean hasSeenForAllTime(Noticeable target,
                                     Collection<Status> statuses) {
        return buildHasMethod(target, statuses, seenForAllTime);
    }

    @Override
    public boolean hasSeenNow(Noticeable target,
                              Collection<Status> statuses) {
        return buildHasMethod(target, statuses, seenNow);
    }

    public static class HumanoidBuilder {
        private String name;
        private Collection<Status> statuses;
        private int countOfStretchArms;
        private Collection<Role> roles;
        private Collection<EventHear> heardForAllTime;
        private Collection<EventHear> heardNow;
        private Collection<EventSeen> seenForAllTime;
        private Collection<EventSeen> seenNow;

        public HumanoidBuilder name(String name) {
            this.name = name;
            return this;
        }
        public HumanoidBuilder statuses(Collection<Status> statuses) {
            this.statuses = statuses;
            return this;
        }
        public HumanoidBuilder countOfStretchArms(int countOfStretchArms) {
            if (countOfStretchArms < 0) {
                throw new IllegalArgumentException(
                        "Количество вытягиваний рук должно быть больше 0");
            }
            this.countOfStretchArms = countOfStretchArms;
            return this;
        }
        public HumanoidBuilder roles(Collection<Role> roles) {
            this.roles = roles;
            return this;
        }
        public HumanoidBuilder heardForAllTime(Collection<EventHear> heardForAllTime) {
            this.heardForAllTime = heardForAllTime;
            return this;
        }
        public HumanoidBuilder heardNow(Collection<EventHear> heardNow) {
            this.heardNow = heardNow;
            return this;
        }
        public HumanoidBuilder seenForAllTime(Collection<EventSeen> seenForAllTime) {
            this.seenForAllTime = seenForAllTime;
            return this;
        }
        public HumanoidBuilder seenNow(Collection<EventSeen> seenNow) {
            this.seenNow = seenNow;
            return this;
        }
        public Humanoid build() {
            return new Humanoid(this) {
            };
        }
    }

}
