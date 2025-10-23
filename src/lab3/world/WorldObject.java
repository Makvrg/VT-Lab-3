package lab3.world;

public abstract class WorldObject {

    private final String name;

    protected WorldObject(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не должно быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "WorldObject{"
                + "name=" + name
                + '}';
    }

}
