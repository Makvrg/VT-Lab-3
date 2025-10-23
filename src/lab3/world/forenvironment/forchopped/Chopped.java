package lab3.world.forenvironment.forchopped;

import lab3.world.WorldObject;

public abstract class Chopped extends WorldObject {

    public Chopped(String name) {
        super(name);
    }

    @Override
    public String toString() {
        return "Chopped{"
                + super.toString()
                + "}";
    }

}
