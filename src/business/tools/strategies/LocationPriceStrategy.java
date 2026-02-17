package business.tools.strategies;

import business.tools.interfaces.PriceStrategy;

public class LocationPriceStrategy implements PriceStrategy {
    @Override
    public int get(String location) {
        return switch (location) {
            case "Viborg" -> 1200;
            case "Sochi" -> 3400;
            case "Petrozavodsk" -> 2700;
            case "Murmansk" -> 3000;
            case "Moscow" -> 2400;
            default -> 1000;
        };
    }
}
