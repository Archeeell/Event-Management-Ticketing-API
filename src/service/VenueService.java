package service;

import model.Venue;
import repository.VenueRepository;

import java.sql.SQLException;
import java.util.List;

public class VenueService {

    private final VenueRepository venueRepository = new VenueRepository();

    public Venue createVenue(Venue venue) throws SQLException {
        return venueRepository.create(venue);
    }

    public Venue getVenueById(String id) throws SQLException {
        return venueRepository.findById(id);
    }

    public List<Venue> getAllVenues() throws SQLException {
        return venueRepository.findAll();
    }

    public Venue updateVenue(Venue venue) throws SQLException {
        return venueRepository.update(venue);
    }
}