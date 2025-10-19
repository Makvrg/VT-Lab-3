package forcharacters.enums;

import forcharacters.characters.Humanoid;

public enum Status {

    SWEATY_FOREHEAD("Потный лоб") {
        @Override
        public void action(Humanoid actor) {
            if (actor.hasStatus(SWEATY_FOREHEAD)) {
                actor.removeStatus(SWEATY_FOREHEAD);
                System.out.println(actor.getName() +
                                   " протёр пот со лба");
            } else {
                System.out.println(actor.getName() +
                                   " протёр свой сухой лоб");
            }
        }
    },
    FATIGUE("Усталость") {
        @Override
        public void action(Humanoid actor) {
            actor.removeStatus(FATIGUE);
            actor.removeStatus(DYSPNEA);
            System.out.println(actor.getName() +
                               " отдышался и отдохнул");
        }
    },
    DYSPNEA("Запыхался") {
        @Override
        public void action(Humanoid actor) {
            actor.removeStatus(DYSPNEA);
            System.out.println(actor.getName() +
                    " отдышался");
        }
    };

    private final String title;

    Status(String title) {
        this.title = title;
    }

    public abstract void action(Humanoid actor);

    @Override
    public String toString() {
        return title;
    }

}
