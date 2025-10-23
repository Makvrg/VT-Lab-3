package lab3.world.forcharacters.enums;

import lab3.world.forcharacters.characters.Entity;
import lab3.world.forcharacters.interfaces.HasStatus;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public enum Status {

    SWEATY_FOREHEAD("Потный лоб") {
        @Override
        public void action(HasStatus actor) {
            if (actor.hasStatus(SWEATY_FOREHEAD)) {
                actor.removeStatus(SWEATY_FOREHEAD);
                System.out.println(((Entity) actor).getName() +
                                   " протёр пот со лба");
            } else {
                System.out.println(((Entity) actor).getName() +
                                   " протёр свой сухой лоб");
            }
        }
    },
    FATIGUE("Усталость") {
        @Override
        public void action(HasStatus actor) {
            actor.removeStatus(FATIGUE);
            actor.removeStatus(DYSPNEA);
            System.out.println(((Entity) actor).getName() +
                               " отдышался и отдохнул");
        }
    },
    DYSPNEA("Запыхался") {
        @Override
        public void action(HasStatus actor) {
            actor.removeStatus(DYSPNEA);
            System.out.println(((Entity) actor).getName() +
                               " отдышался");
        }
    },
    RUNS("Бежит") {
        @Override
        public void action(HasStatus actor) {
            actor.removeStatus(RUNS);
            actor.addStatus(STANDS_STILL);
            System.out.println(((Entity) actor).getName() +
                               " остановился");
        }
    },
    STANDS_STILL("Стоит на месте") {
        @Override
        public void action(HasStatus actor) {
            actor.removeStatus(STANDS_STILL);
            actor.addStatus(RUNS);
            System.out.println(((Entity) actor).getName() +
                               " перешёл на бег");
        }
    };

    private final String title;

    public static Set<Status> getHearStatuses() {
        return new HashSet<>(List.of(RUNS));
    }

    public static Set<Status> getSeenStatuses() {
        return new HashSet<>(List.of(SWEATY_FOREHEAD, FATIGUE,
                                     DYSPNEA, RUNS, STANDS_STILL));
    }

    Status(String title) {
        this.title = title;
    }

    public abstract void action(HasStatus actor);

    @Override
    public String toString() {
        return title;
    }

}
