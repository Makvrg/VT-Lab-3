package lab3;

import lab3.world.WorldObject;
import lab3.world.forcharacters.characters.Entity;
import lab3.world.forcharacters.characters.Humanoid;
import lab3.world.forcharacters.enums.FamilyTies;
import lab3.world.forcharacters.enums.Gender;
import lab3.world.forcharacters.enums.Role;
import lab3.world.forcharacters.enums.Status;
import lab3.world.forcharacters.exceptions.IsNoChopped;
import lab3.world.forcharacters.exceptions.IsNoRole;
import lab3.world.forcharacters.interfaces.sensitivity.Noticeable;
import lab3.world.forcharacters.interfaces.sensitivity.events.AbstractEvent;
import lab3.world.forcharacters.interfaces.sensitivity.events.EventHear;
import lab3.world.forcharacters.interfaces.sensitivity.events.EventSeen;
import lab3.world.forenvironment.forchopped.Tree;

import java.util.List;

public class Plot {

    public static void main(String[] args) {

        System.out.println();
        System.out.println("Подготовка персонажей и окружения");
        System.out.println();

        Tree oak = new Tree("Дуб");

        Humanoid lemon = new Humanoid.HumanoidBuilder()
                .name("Лимон")
                .gender(Gender.MAN)
                .statuses(List.of(Status.RUNS))
                .countOfStretchArms(0)
                .build();

        Humanoid sonLemon = new Humanoid.HumanoidBuilder()
                .name("Лимончик-Сын")
                .gender(Gender.MAN)
                .statuses(List.of(Status.RUNS))
                .countOfStretchArms(0)
                .build();

        Humanoid daughterLemon = new Humanoid.HumanoidBuilder()
                .name("Лимончик-Дочь")
                .gender(Gender.WOMAN)
                .statuses(List.of(Status.RUNS))
                .countOfStretchArms(0)
                .heardForAllTime(
                        List.of(
                                new EventHear(lemon, lemon.getStatuses()),
                                new EventHear(sonLemon, sonLemon.getStatuses())
                        )
                )
                .heardNow(
                        List.of(
                                new EventHear(lemon, lemon.getStatuses()),
                                new EventHear(sonLemon, sonLemon.getStatuses())
                        )
                )
                .seenForAllTime(
                        List.of(
                                new EventSeen(sonLemon, sonLemon.getStatuses()),
                                new EventSeen(lemon, lemon.getStatuses())
                        )
                )
                .seenNow(
                        List.of(
                                new EventSeen(sonLemon, sonLemon.getStatuses()),
                                new EventSeen(lemon, lemon.getStatuses())
                        )
                )
                .build();
        List<AbstractEvent> lemonHearEvents = List.of(
                new EventHear(sonLemon, sonLemon.getStatuses()),
                new EventHear(daughterLemon, daughterLemon.getStatuses())
        );
        List<AbstractEvent> lemonSeenEvents = List.of(
                new EventSeen(sonLemon, sonLemon.getStatuses()),
                new EventSeen(daughterLemon, daughterLemon.getStatuses())
        );
        for (AbstractEvent event : lemonSeenEvents) {
            lemon.see(event);
        }
        for (AbstractEvent event : lemonHearEvents) {
            lemon.hear(event);
        }

        List<AbstractEvent> sonLemonHearEvents = List.of(
                new EventHear(lemon, lemon.getStatuses()),
                new EventHear(daughterLemon, daughterLemon.getStatuses())
        );
        List<AbstractEvent> sonLemonSeenEvents = List.of(
                new EventSeen(lemon, lemon.getStatuses()),
                new EventSeen(daughterLemon, daughterLemon.getStatuses())
        );
        for (AbstractEvent event : sonLemonSeenEvents) {
            sonLemon.see(event);
        }
        for (AbstractEvent event : sonLemonHearEvents) {
            sonLemon.hear(event);
        }


        System.out.println();


        Humanoid grape = new Humanoid.HumanoidBuilder()
                .name("Виноградинка")
                .gender(Gender.MAN)
                .roles(List.of(Role.MASTER))
                .statuses(List.of(Status.RUNS, Status.DYSPNEA, Status.FATIGUE))
                .build();
        Humanoid pumpkin = new Humanoid.HumanoidBuilder()
                .name("Тыква")
                .gender(Gender.MAN)
                .familyTies(List.of(FamilyTies.GODFATHER))
                .statuses(List.of(Status.RUNS, Status.DYSPNEA, Status.FATIGUE))
                .build();
        Humanoid blueberry = new Humanoid.HumanoidBuilder()
                .name("Черника")
                .gender(Gender.MAN)
                .familyTies(List.of(FamilyTies.GODFATHER))
                .statuses(List.of(Status.RUNS, Status.DYSPNEA, Status.FATIGUE))
                .build();
        Humanoid peas = new Humanoid.HumanoidBuilder()
                .name("Горошек")
                .gender(Gender.MAN)
                .roles(List.of(Role.ADVOCATE))
                .statuses(List.of(Status.RUNS, Status.DYSPNEA, Status.FATIGUE))
                .build();
        Humanoid pear = new Humanoid.HumanoidBuilder()
                .name("Груша")
                .gender(Gender.MAN)
                .roles(List.of(Role.VIOLINIST))
                .statuses(List.of(Status.RUNS, Status.DYSPNEA, Status.FATIGUE))
                .build();
        Humanoid pumpkinGirl = new Humanoid.HumanoidBuilder()
                .name("Тыквочка")
                .gender(Gender.WOMAN)
                .familyTies(List.of(FamilyTies.GODMOTHER))
                .statuses(List.of(Status.RUNS, Status.DYSPNEA, Status.FATIGUE))
                .build();

        List.of(pumpkin, blueberry, peas, pear, pumpkinGirl).forEach(grape::beHear);
        List.of(pumpkin, blueberry, peas, pear, pumpkinGirl).forEach(grape::beSeen);

        List.of(grape, blueberry, peas, pear, pumpkinGirl).forEach(pumpkin::beHear);
        List.of(grape, blueberry, peas, pear, pumpkinGirl).forEach(pumpkin::beHear);

        List.of(pumpkin, grape, peas, pear, pumpkinGirl).forEach(blueberry::beHear);
        List.of(pumpkin, grape, peas, pear, pumpkinGirl).forEach(blueberry::beHear);

        List.of(pumpkin, grape, blueberry, pear, pumpkinGirl).forEach(peas::beHear);
        List.of(pumpkin, grape, blueberry, pear, pumpkinGirl).forEach(peas::beHear);

        List.of(pumpkin, grape, peas, blueberry, pumpkinGirl).forEach(pear::beHear);
        List.of(pumpkin, grape, peas, blueberry, pumpkinGirl).forEach(pear::beHear);

        List.of(pumpkin, grape, peas, blueberry, pear).forEach(pumpkinGirl::beHear);
        List.of(pumpkin, grape, peas, blueberry, pear).forEach(pumpkinGirl::beHear);


        Humanoid onion = new Humanoid.HumanoidBuilder()
                .name("Чиполлино")
                .gender(Gender.MAN)
                .statuses(List.of(Status.STANDS_STILL))
                .build();


        Humanoid woodChopper = new Humanoid.HumanoidBuilder()
                .name("Дровосек")
                .gender(Gender.MAN)
                .statuses(List.of(Status.SWEATY_FOREHEAD, Status.STANDS_STILL))
                .countOfStretchArms(1)
                .roles(List.of(Role.WOODCUTTER))
                .heardForAllTime(
                        List.of(
                                new EventHear(lemon, lemon.getStatuses()),
                                new EventHear(sonLemon, sonLemon.getStatuses()),
                                new EventHear(daughterLemon, daughterLemon.getStatuses())
                        )
                )
                .seenForAllTime(
                        List.of(
                                new EventSeen(lemon, lemon.getStatuses()),
                                new EventSeen(sonLemon, sonLemon.getStatuses()),
                                new EventSeen(daughterLemon, daughterLemon.getStatuses()),
                                new EventSeen(onion, onion.getStatuses())
                        )
                )
                .seenNow(
                        List.of(
                                new EventSeen(lemon, lemon.getStatuses()),
                                new EventSeen(sonLemon, sonLemon.getStatuses()),
                                new EventSeen(daughterLemon, daughterLemon.getStatuses())
                        )
                )
                .build();

        System.out.println();
        System.out.println("Окончание подготовки");
        System.out.println();

        woodChopper.stretchArms();

        Status.SWEATY_FOREHEAD.action(woodChopper);

        try {
            Role.WOODCUTTER.action(woodChopper, oak);
        } catch (IsNoRole e) {
            System.out.println("Я поймал исключение о недоступной роли!"
                    + e.getMessage());
        } catch (IsNoChopped e) {
            System.out.println("Я поймал исключение о неразрубаемом объекте!"
                    + e.getMessage());
        }

        System.out.println(woodChopper.getName() + " глядит на ");
        for (AbstractEvent event : woodChopper.getSeenNow()) {
            System.out.print(((WorldObject) event.getSource()).getName()
                    + " " + event.getProperties() + " ");
        }

        System.out.println();

        for (Noticeable noticeable : List.of(lemon, sonLemon, daughterLemon)) {
            woodChopper.breakSeen(noticeable);
        }

        System.out.println("Не прошло и четверти часа");

        System.out.print(woodChopper.getName());
        if (woodChopper.hasHeardForAllTime(null, List.of(Status.RUNS))) {
            System.out.println(" опять услышал быстрые шаги");
        } else {
            System.out.println(" впервые услышал быстрые шаги");
        }

        List<AbstractEvent> woodChopperHearList = List.of(
                new EventHear(null, grape.getStatuses()),
                new EventHear(null, pumpkin.getStatuses()),
                new EventHear(null, blueberry.getStatuses()),
                new EventHear(null, peas.getStatuses()),
                new EventHear(null, pear.getStatuses()),
                new EventHear(null, pumpkinGirl.getStatuses())
        );
        List<AbstractEvent> woodChopperSeenList = List.of(
                new EventSeen(grape, grape.getStatuses()),
                new EventSeen(pumpkin, pumpkin.getStatuses()),
                new EventSeen(blueberry, blueberry.getStatuses()),
                new EventSeen(peas, peas.getStatuses()),
                new EventSeen(pear, pear.getStatuses()),
                new EventSeen(pumpkinGirl, pumpkinGirl.getStatuses())
        );
        woodChopperHearList.forEach(woodChopper::hear);
        woodChopperSeenList.forEach(woodChopper::see);

        System.out.println(woodChopper.getName() + " знал, что это:");
        for (AbstractEvent event : woodChopper.getSeenNow()) {
            System.out.println(((Humanoid) event.getSource()).getRoles() + " "
                    + ((Entity) event.getSource()).getFamilyTies() + " "
                    + ((WorldObject) event.getSource()).getName());
        }

        System.out.println();

        Status.RUNS.action(grape);
        Status.RUNS.action(pumpkin);
        Status.RUNS.action(blueberry);
        Status.RUNS.action(peas);
        Status.RUNS.action(pear);
        Status.RUNS.action(pumpkinGirl);

        System.out.println();

        Status.FATIGUE.action(grape);
        Status.FATIGUE.action(pumpkin);
        Status.FATIGUE.action(blueberry);
        Status.FATIGUE.action(peas);
        Status.FATIGUE.action(pear);
        Status.FATIGUE.action(pumpkinGirl);

        System.out.println();

        System.out.print(grape.getName());

        grape.didYouSeen(woodChopper, "Чиполлино", Gender.MAN);

    }

}
