package model;

public class SportMatch extends Event {

    public SportMatch() {
        setType("sport_match");
    }

    public SportMatch(String id, String name,
                    String venueId, String organizerId,
                    String date, double basePrice) {

        super(id, "sport_match", name, venueId, organizerId, date, basePrice);
    }

    @Override
    public double calculateTicketPrice(String category) {
        
        if (category == null) {
            return getBasePrice();
        }

        switch (category.toLowerCase()) {

            case "vip":
                return getBasePrice() * 2.5;

            case "vvip":
                return getBasePrice() * 5.0;

            case "tribune":
            default:
                return getBasePrice();
        }
    }
}