package lab3.world.forcharacters.enums;

public enum Gender {

    MAN("Мужчина"),
    WOMAN("Женщина"),
    GENDERLESS("Бесполый");

    private final String title;

    Gender(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return title;
    }

}
