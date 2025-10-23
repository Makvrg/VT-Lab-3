package lab3.world.forenvironment.forchopped.enums;

public enum ChoppingProgress {

    INTACT("Неповреждённое"),
    PARTIALLY_CHOPPED("Частично порублено"),
    CHOPPED("Разрублено");

    private final String title;

    ChoppingProgress(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }

}
