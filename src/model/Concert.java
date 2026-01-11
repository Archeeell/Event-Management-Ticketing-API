package model;

public class Concert extends Event implements Refundable {

public Concert() {
    setType("concert");
}

public Concert(String id, String name,
            String venueId, String organizerId,
            String date, double basePrice) {

    super(id, "concert", name, venueId, organizerId, date, basePrice);
}

@Override
public double calculateTicketPrice(String category) {

    if (category == null) {
        return getBasePrice();
    }

    switch (category.toLowerCase()) {

        case "vip":
            return getBasePrice() * 3.0;

        case "festival":
            return getBasePrice() * 0.7;

        case "regular":
        default:
            return getBasePrice();
    }
}

@Override
public double calculateRefund(int daysBeforeEvent) {

    if (daysBeforeEvent > 14) {
        return 1.0;
    }

    if (daysBeforeEvent >= 7) {
        return 0.5;
    }

    return 0.0;
}

@Override
public boolean isRefundable() {
    return true;
}

}
