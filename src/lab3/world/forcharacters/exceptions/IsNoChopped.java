package lab3.world.forcharacters.exceptions;

public class IsNoChopped extends Exception {

    public IsNoChopped(String objectName) {
        super(objectName);
    }

    @Override
    public String getMessage() {
        return "Нельзя рубить объект (" + super.getMessage() + ")";
    }

}
