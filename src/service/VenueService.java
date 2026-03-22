package service;

import model.Venue;
import repository.VenueRepository;
import java.util.List;

public class VenueService {
    private final VenueRepository venueRepository;

    public VenueService() {
        this.venueRepository = new VenueRepository();
    }

        public Venue createVenue(Venue venue) throws Exception {
        return venueRepository.create(venue);
    }

    public Venue getVenueById(String id) throws Exception {
        return venueRepository.findById(id);
    }

    public List<Venue> getAllVenues() throws Exception {
        return venueRepository.findAll();
    }

    public Venue updateVenue(String id, Venue updatedVenue) {
        try {
            return venueRepository.update(updatedVenue);

        } catch (Exception e) {
            throw new RuntimeException("Gagal mengupdate venue di database: " + e.getMessage());
        }
    }
}
