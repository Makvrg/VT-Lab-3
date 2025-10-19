package forenvironment.forchopped.tree;

import forenvironment.forchopped.Chopped;
import forenvironment.forchopped.enums.ChoppingProgress;

public abstract class Tree extends Chopped {

    public Tree(String title) {
        super(title);
    }

    public Tree(String title, ChoppingProgress choppingProgress) {
        super(title);
        super.setChopped(choppingProgress);
    }

    @Override
    public void setChoppedOneStage() {
        if (super.getChopped() == ChoppingProgress.INTACT) {
            super.setChopped(ChoppingProgress.PARTIALLY_CHOPPED);
            System.out.println(super.getTitle() +
                               ChoppingProgress.PARTIALLY_CHOPPED);
            return;
        }
        if (super.getChopped() == ChoppingProgress.PARTIALLY_CHOPPED) {
            super.setChoppedToFull();
        }
    }

}
