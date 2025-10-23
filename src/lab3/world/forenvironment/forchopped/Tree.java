package lab3.world.forenvironment.forchopped;

import lab3.world.forenvironment.forchopped.enums.ChoppingProgress;

public class Tree extends Chopped {

    public Tree(String name) {
        super(name);
    }

    public Tree(String name, ChoppingProgress choppingProgress) {
        this(name);
        super.setChopped(choppingProgress);
    }

    @Override
    public void setChoppedOneStage() {
        if (super.getChopped() == ChoppingProgress.INTACT) {
            super.setChopped(ChoppingProgress.PARTIALLY_CHOPPED);
            System.out.println(super.getName() + " " +
                               ChoppingProgress.PARTIALLY_CHOPPED);
            return;
        }
        if (super.getChopped() == ChoppingProgress.PARTIALLY_CHOPPED) {
            super.setChoppedToFull();
        }
    }

    @Override
    public String toString() {
        return "Tree{" +
                super.toString() +
                "}";
    }

}
