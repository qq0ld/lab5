package business.tools.strategies;

import business.tools.interfaces.TariffStrategy;

public class TariffCoefficientStrategy implements TariffStrategy {
    @Override
    public double get(String tariff) {
        return switch (tariff) {
            case "Coupe" -> 2.0;
            case "Seat" -> 1.2;
            case "PlatsKart" -> 1.5;
            default -> 1.0;
        };
    }
}
