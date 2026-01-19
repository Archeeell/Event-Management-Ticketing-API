package repository;

import database.DatabaseManager;
import model.Ticket;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketRepository {

    public Ticket create(Ticket ticket) throws SQLException {

        String sql = """
            INSERT INTO tickets
            (id, event_id, user_id, category,
             quantity, unit_price, total_price,
             purchase_date, status, refund_amount)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ticket.getId());
            ps.setString(2, ticket.getEventId());
            ps.setString(3, ticket.getUserId());
            ps.setString(4, ticket.getCategory());
            ps.setInt(5, ticket.getQuantity());
            ps.setDouble(6, ticket.getUnitPrice());
            ps.setDouble(7, ticket.getTotalPrice());
            ps.setString(8, ticket.getPurchaseDate());
            ps.setString(9, ticket.getStatus());
            ps.setDouble(10, ticket.getRefundAmount());

            ps.executeUpdate();
        }

        return ticket;
    }

    public Ticket findById(String id) throws SQLException {

        String sql = "SELECT * FROM tickets WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapResultSetToTicket(rs);
                }
            }
        }

        return null;
    }

    public List<Ticket> findAll() throws SQLException {

        List<Ticket> tickets = new ArrayList<>();

        String sql = "SELECT * FROM tickets";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tickets.add(mapResultSetToTicket(rs));
            }
        }

        return tickets;
    }

    public List<Ticket> findByEventId(String eventId) throws SQLException {

        List<Ticket> tickets = new ArrayList<>();

        String sql = "SELECT * FROM tickets WHERE event_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, eventId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    tickets.add(mapResultSetToTicket(rs));
                }
            }
        }

        return tickets;
    }

    public List<Ticket> findByUserId(String userId) throws SQLException {

        List<Ticket> tickets = new ArrayList<>();

        String sql = "SELECT * FROM tickets WHERE user_id = ?";

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    tickets.add(mapResultSetToTicket(rs));
                }
            }
        }

        return tickets;
    }

    public Ticket update(Ticket ticket) throws SQLException {

        String sql = """
            UPDATE tickets
            SET status = ?, refund_amount = ?
            WHERE id = ?
            """;

        try (Connection conn = DatabaseManager.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ticket.getStatus());
            ps.setDouble(2, ticket.getRefundAmount());
            ps.setString(3, ticket.getId());

            ps.executeUpdate();
        }

        return ticket;
    }

    private Ticket mapResultSetToTicket(ResultSet rs) throws SQLException {

        return new Ticket(
                rs.getString("id"),
                rs.getString("event_id"),
                rs.getString("user_id"),
                rs.getString("category"),
                rs.getInt("quantity"),
                rs.getDouble("unit_price"),
                rs.getDouble("total_price"),
                rs.getString("purchase_date"),
                rs.getString("status"),
                rs.getDouble("refund_amount")
        );
    }
}