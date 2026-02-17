package business;

import business.tools.Check;
import business.tools.PriceCalculator;
import business.tools.enums.Location;
import business.tools.strategies.LocationPriceStrategy;
import business.tools.enums.Tariff;
import business.tools.strategies.TariffCoefficientStrategy;
import business.tools.interfaces.Showable;

import java.util.*;


@SuppressWarnings({"unused", "FieldCanBeLocal", "ClassCanBeRecord"})
public class Ticket implements Showable {
    private static final Scanner sc = new Scanner(System.in);
    private final String tariff;
    private final String mesto;
    private final int price;

    public static ArrayList<Integer> prices;

    public Ticket(String tariff, String mesto, int price) {
        this.tariff = tariff;
        this.mesto = mesto;
        this.price = price;
    }

    public static Ticket buy() {
        LocationPriceStrategy locationStrategy = new LocationPriceStrategy();
        TariffCoefficientStrategy tariffStrategy = new TariffCoefficientStrategy();

        PriceCalculator calculator = new PriceCalculator(locationStrategy, tariffStrategy);

        String mesto = Check.CheckLocation(sc);

        Check.varianti(mesto, calculator);
        System.out.println();

        String tariff = Check.CheckTariff(sc);

        int totalPrice = calculator.calculatePrice(mesto, tariff);

        return new Ticket(tariff, mesto, totalPrice);
    }

    public static Ticket buyRand() {
        LocationPriceStrategy locationStrategy = new LocationPriceStrategy();
        TariffCoefficientStrategy tariffStrategy = new TariffCoefficientStrategy();
        PriceCalculator calculator = new PriceCalculator(locationStrategy, tariffStrategy);

        List<Tariff> tariffs = Arrays.asList(Tariff.values());
        String tariff = tariffs.get(new Random().nextInt(tariffs.size())).toString();

        List<Location> location = Arrays.asList(Location.values());
        String mesto = location.get(new Random().nextInt(location.size())).toString();

        int totalPrice = calculator.calculatePrice(mesto, tariff);

        return new Ticket(tariff, mesto, totalPrice);
    }

    public String getTariff() {
        return tariff;
    }

    public int getPrice() {
        return price;
    }

    public String getMesto() {
        return mesto;
    }

    @Override
    public String toString() {
        return String.format("Билет: тариф %s направление %s цена %d руб.\n", tariff, mesto, price);
    }
}
