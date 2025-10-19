package forcharacters.characters;

import forcharacters.enums.Role;
import forcharacters.enums.Status;
import forcharacters.interfaces.HasArms;
import forcharacters.interfaces.HasRole;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class Humanoid extends Entity implements HasArms, HasRole {

    private int countOfStretchArms;
    private final List<Role> roles;

    public Humanoid(Builder builder) {
        super(builder.name, builder.statuses);
        this.countOfStretchArms = builder.countOfStretchArms;
        this.roles = builder.roles;
    }

    @Override
    public int getCountOfStretchArms() {
        return countOfStretchArms;
    }

    @Override
    public void stretchArms() {
        if (countOfStretchArms != 0) {
            System.out.println(getName() + " снова вытянул руки по швам");
        } else {
            System.out.println(getName() + " вытянул руки по швам");
        }
        countOfStretchArms++;
    }

    @Override
    public List<Role> getRoles() {
        return List.copyOf(roles);
    }

    @Override
    public boolean hasRole(Role role) {
        return roles.contains(role);
    }

    public static class Builder {
        private String name;
        private List<Status> statuses;
        private int countOfStretchArms;
        private List<Role> roles;

        public Builder name(String name) {
            this.name = name;
            return this;
        }
        public Builder statuses(List<Status> statuses) {
            this.statuses = statuses;
            return this;
        }
        public Builder countOfStretchArms(int countOfStretchArms) {
            if (countOfStretchArms < 0) {
                throw new IllegalArgumentException(
                        "Количество вытягиваний рук должно быть больше 0");
            }
            this.countOfStretchArms = countOfStretchArms;
            return this;
        }
        public Builder roles(Collection<Role> roles) {
            this.roles = new ArrayList<>(roles);
            return this;
        }

        public Humanoid build() {
            return new Humanoid(this) {
            };
        }
    }

}
