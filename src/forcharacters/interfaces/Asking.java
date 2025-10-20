package forcharacters.interfaces;

import forcharacters.enums.Status;
import forcharacters.interfaces.sensitivity.Listener;
import forcharacters.interfaces.sensitivity.Noticeable;
import forcharacters.interfaces.sensitivity.Observer;

import java.util.Collection;

public interface Asking {

    default boolean didYouSeen(Observer observer,
                              Noticeable noticeable,
                              Collection<Status> statuses) {
        return observer.hasSeenForAllTime(noticeable, statuses);
    }

    default boolean didYouSee(Observer observer,
                                    Noticeable noticeable,
                                    Collection<Status> statuses) {
        return observer.hasSeenNow(noticeable, statuses);
    }

    default boolean didYouHead(Listener listener,
                              Noticeable noticeable,
                              Collection<Status> statuses) {
        return listener.hasHeardForAllTime(noticeable, statuses);
    }

    default boolean didYouHear(Listener listener,
                                     Noticeable noticeable,
                                     Collection<Status> statuses) {
        return listener.hasHeardNow(noticeable, statuses);
    }

}
