package repository;

import database.DatabaseManager;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventRepository {

    public Event create(Event event) throws SQLException {

        String sql = """
            INSERT INTO events
            (id, type, name, venue_id, organizer_id, date, base_price)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, event.getId());
            ps.setString(2, event.getType());
            ps.setString(3, event.getName());
            ps.setString(4, event.getVenueId());
            ps.setString(5, event.getOrganizerId());
            ps.setString(6, event.getDate());
            ps.setDouble(7, event.getBasePrice());

            ps.executeUpdate();
        }

        return event;
    }

    public Event findById(String id) throws SQLException {

        String sql = "SELECT * FROM events WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToEvent(rs);
                }
            }
        }

        return null;
    }

    public List<Event> findAll() throws SQLException {

        List<Event> events = new ArrayList<>();

        String sql = "SELECT * FROM events";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                events.add(mapResultSetToEvent(rs));
            }
        }

        return events;
    }

    public List<Event> findByType(String type) throws SQLException {

        List<Event> events = new ArrayList<>();

        String sql = "SELECT * FROM events WHERE type = ?";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, type);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    events.add(mapResultSetToEvent(rs));
                }
            }
        }

        return events;
    }

    public Event update(Event event) throws SQLException {

        String sql = """
            UPDATE events
            SET name = ?, date = ?, base_price = ?
            WHERE id = ?
            """;

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, event.getName());
            ps.setString(2, event.getDate());
            ps.setDouble(3, event.getBasePrice());
            ps.setString(4, event.getId());

            ps.executeUpdate();
        }

        return event;
    }

    private Event mapResultSetToEvent(ResultSet rs) throws SQLException {

        String type = rs.getString("type");

        String id = rs.getString("id");
        String name = rs.getString("name");
        String venueId = rs.getString("venue_id");
        String organizerId = rs.getString("organizer_id");
        String date = rs.getString("date");
        double basePrice = rs.getDouble("base_price");

        switch (type) {

            case "concert":
                return new Concert(
                        id,
                        name,
                        venueId,
                        organizerId,
                        date,
                        basePrice
                );

            case "seminar":
                return new Seminar(
                        id,
                        name,
                        venueId,
                        organizerId,
                        date,
                        basePrice
                );

            case "sport_match":
                return new SportMatch(
                        id,
                        name,
                        venueId,
                        organizerId,
                        date,
                        basePrice
                );

            default:
                return null;
        }
    }
}