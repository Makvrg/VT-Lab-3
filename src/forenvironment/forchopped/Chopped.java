package forenvironment.forchopped;

import forenvironment.forchopped.enums.ChoppingProgress;

public abstract class Chopped {

    private final String title;
    private ChoppingProgress chopped = ChoppingProgress.INTACT;

    public Chopped(String title) {
        this.title = title;
    }

    public Chopped(String title, ChoppingProgress chopped) {
        this(title);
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
        System.out.println(title + " полностью срублено");
    }

    public String getTitle() {
        return title;
    }

    public ChoppingProgress getChopped() {
        return chopped;
    }

}
