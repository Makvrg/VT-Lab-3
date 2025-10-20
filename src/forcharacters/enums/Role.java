package forcharacters.enums;

import forcharacters.characters.Humanoid;
import forenvironment.forchopped.Chopped;
import forenvironment.forchopped.enums.ChoppingProgress;

public enum Role {

    WOODCUTTER("Дровосек") {
        @Override
        public void action(Humanoid actor, Object target) {
            if (target instanceof Chopped chopped) {
                if (chopped.getChopped() != ChoppingProgress.CHOPPED) {
                    System.out.println(actor.getName() +
                                       " приступил к рубке " +
                                       chopped.getTitle());
                    chopped.setChoppedOneStage();
                } else {
                    System.out.println(actor.getName() +
                                       " захотел порубить " +
                                       chopped.getTitle() +
                                       ", но оно уже порублено");
                }
            } else {  // TODO Реализовать исключение
                System.out.println(actor.getName() +
                                   " захотел порубить то, что нельзя");
            }
        }
    };

    private final String title;

    Role(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }

    public abstract void action(Humanoid actor, Object target);

}
