package repository;

import database.DatabaseManager;
import model.Venue;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VenueRepository {

    public Venue create(Venue venue) throws SQLException {

        String sql = """
            INSERT INTO venues(id, name, address, max_capacity)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, venue.getId());
            ps.setString(2, venue.getName());
            ps.setString(3, venue.getAddress());
            ps.setInt(4, venue.getMaxCapacity());

            ps.executeUpdate();
        }

        return venue;
    }

    public Venue findById(String id) throws SQLException {

        String sql = "SELECT * FROM venues WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToVenue(rs);
                }
            }
        }

        return null;
    }

    public List<Venue> findAll() throws SQLException {

        List<Venue> venues = new ArrayList<>();

        String sql = "SELECT * FROM venues";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                venues.add(mapResultSetToVenue(rs));
            }
        }

        return venues;
    }

    public Venue update(Venue venue) throws SQLException {

        String sql = """
            UPDATE venues
            SET name = ?, address = ?, max_capacity = ?
            WHERE id = ?
            """;

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, venue.getName());
            ps.setString(2, venue.getAddress());
            ps.setInt(3, venue.getMaxCapacity());
            ps.setString(4, venue.getId());

            ps.executeUpdate();
        }

        return venue;
    }

    private Venue mapResultSetToVenue(ResultSet rs) throws SQLException {

        return new Venue(
                rs.getString("id"),
                rs.getString("name"),
                rs.getString("address"),
                rs.getInt("max_capacity")
        );
    }
}