package business.tools;

import business.tools.enums.Location;
import business.tools.enums.Tariff;

import java.util.*;


public class Check {
    public static boolean containsOnlyLetters(String text) {
        if (text == null || text.isEmpty()) {
            return true;
        }
        return !text.matches("[a-zA-Zа-яА-Я]+");
    }

    public static boolean containsOnlyDigits(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        return input.matches("\\d+");
    }

    public static String CheckName(Scanner sc) {
        while (true) {
            System.out.print("Введите имечко: ");
            String input = sc.nextLine().trim();

            if (containsOnlyLetters(input)) {
                System.out.println("Ошибка: можно вводить только буквы!");
                continue;
            }
            return input;
        }
    }

    public static void CheckPassID(Scanner sc) {
        while (true) {
            System.out.print("Введите айди: ");
            String input = sc.nextLine().trim();

            if (!containsOnlyDigits(input)) {
                System.out.println("Ошибка: можно вводить только цифры!");
                continue;
            }
            break;
        }
    }

    public static int CheckMenu(Scanner sc, int min, int max) {
        while (true) {
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Ошибка: ввод не может быть пустым");
                continue;
            }

            try {
                int number = Integer.parseInt(input);

                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println("Ошибка: число должно быть от " + min + " до " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: '" + input + "' не является числом");
            }
        }
    }

    public static void varianti(String mesto, PriceCalculator calculator) {
        Tariff[] allTariffs = Tariff.values();
        for (Tariff t : allTariffs) {
            int totalPrice = calculator.calculatePrice(mesto, t.toString());
            System.out.printf("\nТариф %s : %d", t, totalPrice);
        }
    }

    public static String CheckTariff(Scanner sc) {
        while (true) {
            System.out.println();
            System.out.print("Введите тариф: ");
            String input = sc.nextLine().trim();

            if (containsOnlyLetters(input)) {
                System.out.println("Ошибка: можно вводить только буквы!");
                continue;
            }

            for (Tariff tariff : Tariff.values()) {
                if (tariff.name().equalsIgnoreCase(input)) {
                    return tariff.toString();
                }
            }

            System.out.println("Тариф '" + input + "' не найден.");
        }
    }

    public static String CheckLocation(Scanner sc) {
        while (true) {
            System.out.println("Доступные локации: " + Arrays.toString(Location.values()));
            System.out.print("Введите локацию: ");
            String input = sc.nextLine().trim();

            if (containsOnlyLetters(input)) {
                System.out.println("Только буквы!");
                continue;
            }

            for (Location location : Location.values()) {
                if (location.name().equalsIgnoreCase(input)) {
                    return location.toString();
                }
            }

            System.out.println("Локация " + input + " не найдена.");
        }
    }
}

