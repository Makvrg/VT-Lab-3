package world.forcharacters.enums;

import world.WorldObject;
import world.forcharacters.exceptions.IsNoChopped;
import world.forcharacters.exceptions.IsNoRole;
import world.forcharacters.interfaces.HasRole;
import world.forenvironment.forchopped.Chopped;
import world.forenvironment.forchopped.enums.ChoppingProgress;

public enum Role {

    WOODCUTTER("Дровосек") {
        @Override
        public void action(HasRole actor, Object target) throws IsNoRole, IsNoChopped {
            if (!actor.hasRole(WOODCUTTER)) {
                throw new IsNoRole(WOODCUTTER.toString());
            }
            if (target instanceof Chopped chopped) {
                if (chopped.getChopped() != ChoppingProgress.CHOPPED) {
                    System.out.println(((WorldObject) actor).getName() +
                                       " приступил к рубке " +
                                       chopped.getName());
                    chopped.setChoppedOneStage();
                } else {
                    System.out.println(((WorldObject) actor).getName() +
                                       " захотел порубить " +
                                       chopped.getName() +
                                       ", но оно уже порублено");
                }
            } else {
                throw new IsNoChopped(target.toString());
            }
        }
    },
    MASTER("Мастер") {
        @Override
        public void action(HasRole actor, Object target) throws IsNoRole {
            if (!actor.hasRole(MASTER)) {
                throw new IsNoRole(MASTER.toString());
            }
            System.out.println(((WorldObject) actor).getName() + " - мастер");
        }
    },
    ADVOCATE("Адвокат") {
        @Override
        public void action(HasRole actor, Object target) throws IsNoRole {
            if (!actor.hasRole(ADVOCATE)) {
                throw new IsNoRole(ADVOCATE.toString());
            }
            System.out.println(((WorldObject) actor).getName() + " - адвокат");
        }
    },
    VIOLINIST("Скрипач") {
        @Override
        public void action(HasRole actor, Object target) throws IsNoRole {
            if (!actor.hasRole(VIOLINIST)) {
                throw new IsNoRole(VIOLINIST.toString());
            }
            System.out.println(((WorldObject) actor).getName() + " - скрипач");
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

    public abstract void action(HasRole actor, Object target) throws IsNoRole, IsNoChopped;

}
