package BookMyShow;

public interface PricingStrategy {
    double calculatePrice(ShowSeat showSeat, Show show);
}
