package lab3.world.forcharacters.exceptions;

public class IsNoRole extends Exception {

    public IsNoRole(String role) { super(role); }

    @Override
    public String getMessage() {
        return "Действие этой роли (" + super.getMessage()
                + ") недоступно в связи с её отсутствием у персонажа";
    }

}
