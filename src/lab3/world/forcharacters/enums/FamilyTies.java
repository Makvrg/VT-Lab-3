package lab3.world.forcharacters.enums;

public enum FamilyTies {

    GODFATHER("Кум"),
    GODMOTHER("Кума");

    private final String title;

    FamilyTies(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }

}
