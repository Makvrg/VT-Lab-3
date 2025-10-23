package lab3.world.forenvironment.forchopped;

import lab3.world.WorldObject;
import lab3.world.forenvironment.forchopped.enums.ChoppingProgress;

public abstract class Chopped extends WorldObject {

    private ChoppingProgress chopped = ChoppingProgress.INTACT;

    public Chopped(String name) {
        super(name);
    }

    public Chopped(String name, ChoppingProgress chopped) {
        this(name);
        this.chopped = chopped;
    }

    protected void setChopped(ChoppingProgress choppingProgress) {
        if (choppingProgress == ChoppingProgress.CHOPPED) {
            setChoppedToFull();
        }
        if (choppingProgress.compareTo(chopped) > 0) {
            chopped = choppingProgress;
        }
    }

    public abstract void setChoppedOneStage();

    public void setChoppedToFull() {
        chopped = ChoppingProgress.CHOPPED;
        System.out.println(super.getName() + " полностью срублено");
    }

    public ChoppingProgress getChopped() {
        return chopped;
    }

    @Override
    public String toString() {
        return "Chopped{" +
                super.toString() +
                "chopped=" + chopped +
                '}';
    }

}
