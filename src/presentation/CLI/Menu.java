package presentation.CLI;

import business.tools.Check;
import business.Passenger;
import business.VauxHall;

import java.util.*;


public class Menu {
    public static Scanner sc = new Scanner(System.in);

    public static void menu() {
        VauxHall vh = VauxHall.getInstance();

        while (true) {
            System.out.println();
            System.out.println("1. О вокзале");
            System.out.println("2. Добавить пассажира");
            System.out.println("3. Оставшиеся билеты");
            System.out.println("4. Список пассажиров");
            System.out.println("5. Выход");

            int choice = Check.CheckMenu(sc, 1, 5);
            switch (choice) {
                case 1 -> vh.show();
                case 2 -> {
                    if (100 - vh.getPassengers().size() <= 0) {
                        System.out.println("Билетов больше нет!!!");
                    } else {
                        vh.getPassengers().add(Passenger.create());
                    }
                }
                case 3 -> {
                    System.out.println("Оставшиеся билеты");
                    System.out.println(100 - vh.getPassengers().size());
                    System.out.println();
                }
                case 4 -> vh.printPassengers();
                case 5 -> {
                    System.out.println("Выход.");
                    return;
                }
            }
        }
    }
}
