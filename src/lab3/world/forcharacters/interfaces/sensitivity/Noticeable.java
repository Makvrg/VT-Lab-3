package lab3.world.forcharacters.interfaces.sensitivity;

import java.util.Collection;

public interface Noticeable {

    void beSeen(Observer observer);

    default void beSeen(Collection<Observer> observers) {
        observers.forEach(this::beSeen);
    }

    void beHear(Listener listener);

    default void beHear(Collection<Listener> listeners) {
        listeners.forEach(this::beHear);
    }

}
