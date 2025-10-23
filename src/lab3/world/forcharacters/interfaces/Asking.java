package lab3.world.forcharacters.interfaces;

import lab3.world.WorldObject;
import lab3.world.forcharacters.enums.Gender;
//import lab3.world.forcharacters.enums.Status;
//import lab3.world.forcharacters.interfaces.sensitivity.Listener;
//import lab3.world.forcharacters.interfaces.sensitivity.Noticeable;
import lab3.world.forcharacters.interfaces.sensitivity.Observer;

//import java.util.Collection;

public interface Asking {

    default boolean didYouSeen(Observer observer,
                               String name,
                               Gender gender) {
        System.out.println(" спросил " + ((WorldObject) observer).getName()
                + " о том, видел ли он " + name
                + " с гендером: " + gender);
        return observer.hasSeenForAllTime(name, gender);
    }
//    default boolean didYouSeen(Observer observer,
//                               Noticeable noticeable,
//                               Collection<Status> statuses) {
//        System.out.println(" спросил " + ((WorldObject) observer).getName() +
//                " о том, видел ли он " + ((WorldObject) noticeable).getName() +
//                " со статусами: " + statuses);
//        return observer.hasSeenForAllTime(noticeable, statuses);
//    }
//
//    default boolean didYouSee(Observer observer,
//                              Noticeable noticeable,
//                              Collection<Status> statuses) {
//        System.out.println(" спросил " + ((WorldObject) observer).getName() +
//                " о том, видит ли он " + ((WorldObject) noticeable).getName() +
//                " со статусами: " + statuses);
//        return observer.hasSeenNow(noticeable, statuses);
//    }
//
//    default boolean didYouSee(Observer observer,
//                              String name,
//                              Gender gender) {
//        System.out.println(" спросил " + ((WorldObject) observer).getName() +
//                " о том, видит ли он " + name +
//                " с гендером: " + gender);
//        return observer.hasSeenNow(name, gender);
//    }
//
//    default boolean didYouHeard(Listener listener,
//                                Noticeable noticeable,
//                                Collection<Status> statuses) {
//        System.out.println(" спросил " + ((WorldObject) listener).getName() +
//                " о том, слышал ли он " + ((WorldObject) noticeable).getName() +
//                " со статусами: " + statuses);
//        return listener.hasHeardForAllTime(noticeable, statuses);
//    }
//
//    default boolean didYouHeard(Listener listener,
//                                String name,
//                                Gender gender) {
//        System.out.println(" спросил " + ((WorldObject) listener).getName() +
//                " о том, слышал ли он " + name +
//                " с гендером: " + gender);
//        return listener.hasHeardForAllTime(name, gender);
//    }
//
//    default boolean didYouHear(Listener listener,
//                               Noticeable noticeable,
//                               Collection<Status> statuses) {
//        System.out.println(" спросил " + ((WorldObject) listener).getName() +
//                " о том, слышит ли он " + ((WorldObject) noticeable).getName() +
//                " со статусами: " + statuses);
//        return listener.hasHeardNow(noticeable, statuses);
//    }
//
//    default boolean didYouHear(Listener listener,
//                               String name,
//                               Gender gender) {
//        System.out.println(" спросил " + ((WorldObject) listener).getName() +
//                " о том, слышит ли он " + name +
//                " с гендером: " + gender);
//        return listener.hasHeardNow(name, gender);
//    }

}
