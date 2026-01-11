package model;

public class Seminar extends Event implements Refundable {

    public Seminar() {
        setType("seminar");
    }

    public Seminar(String id, String name,
                String venueId, String organizerId,
                String date, double basePrice) {

        super(id, "seminar", name, venueId, organizerId, date, basePrice);
    }

    @Override
    public double calculateTicketPrice(String category) {

    if (category == null) {
        return getBasePrice();
    }

    return getBasePrice();
    }

    @Override
    public double calculateRefund(int daysBeforeEvent) {

        if (daysBeforeEvent > 1) {
            return 1.0;
        }

        return 0.0;
    }

    @Override
    public boolean isRefundable() {
        return true;
    }
}