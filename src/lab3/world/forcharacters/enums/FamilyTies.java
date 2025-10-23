package lab3.world.forcharacters.enums;

public enum FamilyTies {

    HUSBAND("Муж"),
    WIFE("Жена"),
    MOTHER("Мама"),
    FATHER("Папа"),
    GODFATHER("Кум"),
    GODMOTHER("Кума"),
    SON("Сын"),
    DAUGHTER("Дочь");

    private final String title;

    FamilyTies(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }

}
