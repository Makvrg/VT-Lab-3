package lab3.world.forcharacters.characters;

import lab3.world.WorldObject;
import lab3.world.forcharacters.enums.FamilyTies;
import lab3.world.forcharacters.enums.Gender;
import lab3.world.forcharacters.enums.Role;
import lab3.world.forcharacters.enums.Status;
import lab3.world.forcharacters.interfaces.Asking;
import lab3.world.forcharacters.interfaces.HasArms;
import lab3.world.forcharacters.interfaces.HasRole;
import lab3.world.forcharacters.interfaces.sensitivity.Listener;
import lab3.world.forcharacters.interfaces.sensitivity.Noticeable;
import lab3.world.forcharacters.interfaces.sensitivity.Observer;
import lab3.world.forcharacters.interfaces.sensitivity.events.AbstractEvent;

import java.util.*;
import java.util.stream.Collectors;

public class Humanoid extends Entity implements HasArms,
                                                HasRole,
                                                Listener,
                                                Observer,
                                                Asking {

    private int countOfStretchArms;
    private final Set<Role> roles;

    private List<AbstractEvent> heardForAllTime = new ArrayList<>();
    private Set<AbstractEvent> heardNow = new HashSet<>();

    private List<AbstractEvent> seenForAllTime = new ArrayList<>();
    private Set<AbstractEvent> seenNow = new HashSet<>();

    private Humanoid(HumanoidBuilder builder) {
        super(builder.name, builder.gender,
              builder.familyTies, builder.statuses);
        if (builder.countOfStretchArms < 0) {
            throw new IllegalArgumentException(
                    "Количество вытягиваний рук должно быть больше 0");
        }
        this.countOfStretchArms = builder.countOfStretchArms;
        this.roles = Set.copyOf(builder.roles);

        if (!eventCollectionsIsValid(builder.heardForAllTime, builder.heardNow)) {
            throw new IllegalArgumentException(
                    "Множество услышанных за всё время должно содержать" +
                            " множество тех, кого персонаж слышит прямо сейчас");
        }
        this.heardForAllTime.addAll(builder.heardForAllTime);
        this.heardNow.addAll(builder.heardNow);

        if (!eventCollectionsIsValid(builder.seenForAllTime, builder.seenNow)) {
            throw new IllegalArgumentException(
                    "Множество увиденных за всё время должно содержать" +
                            " множество тех, кого персонаж видит прямо сейчас");
        }
        this.heardForAllTime.addAll(builder.heardForAllTime);
        this.heardNow.addAll(builder.heardNow);
        this.seenForAllTime.addAll(builder.seenForAllTime);
        this.seenNow.addAll(builder.seenNow);
    }

    private boolean eventCollectionsIsValid(Collection<AbstractEvent> forAllTime,
                                            Collection<AbstractEvent> now) {
        Set<Noticeable> noticeablesNow =
                now.stream()
                        .map(AbstractEvent::getSource)
                        .collect(Collectors.toSet());
        if (noticeablesNow.size() > forAllTime.size()) {
            return false;
        }
        Set<Noticeable> noticeablesForAllTime =
                forAllTime.stream()
                        .map(AbstractEvent::getSource)
                        .collect(Collectors.toSet());
        return noticeablesForAllTime.containsAll(noticeablesNow);
    }

    @Override
    public int getCountOfStretchArms() {
        return countOfStretchArms;
    }

    @Override
    public void stretchArms() {
        if (countOfStretchArms != 0) {
            System.out.println(super.getName() +
                               " снова вытянул руки по швам");
        } else {
            System.out.println(super.getName() +
                               " вытянул руки по швам");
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
    public void hear(AbstractEvent eventHear) {
        System.out.println(super.getName() + " услышал и запомнил " +
                ((WorldObject) eventHear.getSource()).getName() +
                " со статусами: " + eventHear.getProperties().toString());
        heardForAllTime.add(eventHear);
        heardNow.add(eventHear);
    }

    @Override
    public List<AbstractEvent> getHeardForAllTime() {
        return List.copyOf(heardForAllTime);
    }

    @Override
    public Set<AbstractEvent> getHeardNow() {
        return Set.copyOf(heardNow);
    }

    @Override
    public void breakHeard(Noticeable audible) {
        for (AbstractEvent event : heardNow) {
            if (event.getSource().equals(audible)) {
                System.out.println(super.getName() + " перестал слышать " +
                        ((WorldObject) event.getSource()).getName());
                heardNow.remove(event);
                return;
            }
        }
    }


    private static boolean buildHasMethodByObjects(
            Noticeable noticeable,
            Collection<Status> statuses,
            Collection<AbstractEvent> eventCollection) {

        boolean noticeableIsNull = noticeable == null;
        boolean statusesIsNull = statuses == null;
        if (noticeableIsNull && statusesIsNull) {
            throw new IllegalArgumentException(
                    "Должно быть задано хотя бы одно условие");
        }
        for (AbstractEvent event : eventCollection) {
            if (noticeableIsNull && event.getProperties().containsAll(statuses)) {
                return true;
            }
            if (statusesIsNull && event.getSource().equals(noticeable)) {
                return true;
            }
            if (event.getSource().equals(noticeable) &&
                    event.getProperties().containsAll(statuses)) {
                return true;
            }
        }
        return false;
    }

    private static boolean buildHasMethodByNamesGender(
            String name,
            Gender gender,
            Collection<AbstractEvent> eventCollection) {

        boolean nameIsNull = name == null;
        boolean genderIsNull = gender == null;
        if (nameIsNull && genderIsNull) {
            throw new IllegalArgumentException(
                    "Должно быть задано хотя бы одно условие");
        }
        for (AbstractEvent event : eventCollection) {
            if (nameIsNull && (event.getSource() instanceof Entity entity) &&
                    entity.getGender().equals(gender)) {
                return true;
            }
            if (genderIsNull &&
                    ((WorldObject) event.getSource()).getName().equals(name)) {
                return true;
            }
            if (((WorldObject) event.getSource()).getName().equals(name) &&
                    (event.getSource() instanceof Entity entity) &&
                    entity.getGender().equals(gender)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public boolean hasHeardForAllTime(Noticeable audible,
                                      Collection<Status> statuses) {
        return buildHasMethodByObjects(audible, statuses, heardForAllTime);
    }

    @Override
    public boolean hasHeardForAllTime(String name, Gender gender) {
        return buildHasMethodByNamesGender(name, gender, heardForAllTime);
    }

    @Override
    public boolean hasHeardNow(Noticeable audible,
                               Collection<Status> statuses) {
        return buildHasMethodByObjects(audible, statuses, heardNow);
    }

    @Override
    public boolean hasHeardNow(String name, Gender gender) {
        return buildHasMethodByNamesGender(name, gender, heardNow);
    }


    @Override
    public void see(AbstractEvent eventSeen) {
        System.out.println(super.getName() + " увидел и запомнил " +
                ((WorldObject) eventSeen.getSource()).getName() +
                " со статусами: " + eventSeen.getProperties().toString());
        seenForAllTime.add(eventSeen);
        seenNow.add(eventSeen);
    }

    @Override
    public List<AbstractEvent> getSeenForAllTime() {
        return List.copyOf(seenForAllTime);
    }

    @Override
    public Set<AbstractEvent> getSeenNow() {
        return Set.copyOf(seenNow);
    }

    @Override
    public void breakSeen(Noticeable target) {
        for (AbstractEvent event : seenNow) {
            if (event.getSource().equals(target)) {
                System.out.println(super.getName() + " перестал видеть " +
                        ((WorldObject) event.getSource()).getName());
                seenNow.remove(event);
                return;
            }
        }
    }

    @Override
    public boolean hasSeenForAllTime(Noticeable target,
                                     Collection<Status> statuses) {
        return buildHasMethodByObjects(target, statuses, seenForAllTime);
    }

    @Override
    public boolean hasSeenForAllTime(String name, Gender gender) {
        return buildHasMethodByNamesGender(name, gender, seenForAllTime);
    }

    @Override
    public boolean hasSeenNow(Noticeable target,
                              Collection<Status> statuses) {
        return buildHasMethodByObjects(target, statuses, seenNow);
    }

    @Override
    public boolean hasSeenNow(String name, Gender gender) {
        return buildHasMethodByNamesGender(name, gender, seenNow);
    }

    @Override
    public String toString() {
        return "Humanoid{" +
                super.toString() +
                "countOfStretchArms=" + countOfStretchArms +
                ", roles=" + roles +
                ", heardForAllTime=" + heardForAllTime +
                ", heardNow=" + heardNow +
                ", seenForAllTime=" + seenForAllTime +
                ", seenNow=" + seenNow +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Humanoid humanoid = (Humanoid) object;
        return Objects.equals(super.getName(), humanoid.getName()) &&
               Objects.equals(super.getGender(), humanoid.getGender()) &&
               Objects.equals(super.getFamilyTies(), humanoid.getFamilyTies()) &&
               Objects.equals(super.getStatuses(), humanoid.getStatuses()) &&
               countOfStretchArms == humanoid.countOfStretchArms &&
               Objects.equals(roles, humanoid.roles) &&
               Objects.equals(heardForAllTime, humanoid.heardForAllTime) &&
               Objects.equals(heardNow, humanoid.heardNow) &&
               Objects.equals(seenForAllTime, humanoid.seenForAllTime) &&
               Objects.equals(seenNow, humanoid.seenNow);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getGender(), getFamilyTies(), getStatuses(),
                            countOfStretchArms, roles,
                            heardForAllTime, heardNow, seenForAllTime, seenNow);
    }


    public static class HumanoidBuilder {
        private String name;
        private Gender gender;
        private Collection<FamilyTies> familyTies = Collections.emptyList();
        private Collection<Status> statuses = Collections.emptySet();
        private int countOfStretchArms;
        private Collection<Role> roles = Collections.emptySet();
        private Collection<AbstractEvent> heardForAllTime = Collections.emptyList();
        private Collection<AbstractEvent> heardNow = Collections.emptySet();
        private Collection<AbstractEvent> seenForAllTime = Collections.emptyList();
        private Collection<AbstractEvent> seenNow = Collections.emptySet();

        public HumanoidBuilder name(String name) {
            this.name = name;
            return this;
        }
        public HumanoidBuilder gender(Gender gender) {
            this.gender = gender;
            return this;
        }
        public HumanoidBuilder familyTies(Collection<FamilyTies> familyTies) {
            if (familyTies != null) this.familyTies = familyTies;
            return this;
        }
        public HumanoidBuilder statuses(Collection<Status> statuses) {
            if (statuses != null) this.statuses = statuses;
            return this;
        }
        public HumanoidBuilder countOfStretchArms(int countOfStretchArms) {
            this.countOfStretchArms = countOfStretchArms;
            return this;
        }
        public HumanoidBuilder roles(Collection<Role> roles) {
            if (roles != null) this.roles = roles;
            return this;
        }
        public HumanoidBuilder heardForAllTime(Collection<AbstractEvent> heardForAllTime) {
            if (heardForAllTime != null) this.heardForAllTime = heardForAllTime;
            return this;
        }
        public HumanoidBuilder heardNow(Collection<AbstractEvent> heardNow) {
            if (heardNow != null) this.heardNow = heardNow;
            return this;
        }
        public HumanoidBuilder seenForAllTime(Collection<AbstractEvent> seenForAllTime) {
            if (seenForAllTime != null) this.seenForAllTime = seenForAllTime;
            return this;
        }
        public HumanoidBuilder seenNow(Collection<AbstractEvent> seenNow) {
            if (seenNow != null) this.seenNow = seenNow;
            return this;
        }
        public Humanoid build() {
            return new Humanoid(this);
        }
    }

}
