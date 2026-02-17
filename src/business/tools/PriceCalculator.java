package business.tools;

import business.tools.interfaces.PriceStrategy;
import business.tools.interfaces.TariffStrategy;

public class PriceCalculator {
    private final PriceStrategy priceStrategy;
    private final TariffStrategy tariffStrategy;

    public PriceCalculator(PriceStrategy priceStrategy, TariffStrategy tariffStrategy) {
        this.priceStrategy = priceStrategy;
        this.tariffStrategy = tariffStrategy;
    }

    public int calculatePrice(String location, String tariff) {
        int basePrice = priceStrategy.get(location);
        double coefficient = tariffStrategy.get(tariff);
        return (int) (basePrice * coefficient);
    }
}
