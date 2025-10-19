package forenvironment.forchopped;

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

    public abstract void setChopped();

    public abstract void setChopped(ChoppingProgress status);

    public String getTitle() {
        return title;
    }

    public ChoppingProgress getChopped() {
        return chopped;
    }

}
