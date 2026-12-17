package events;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import application.DatabaseConnection;

public class PRRepository {

    public static void savePRRecord(PRCall call) throws SQLException {
        String eventSql = """
            INSERT INTO events (event_type, event_date)
            VALUES (?, ?)
            """;

        String prSql = """
            INSERT INTO PR_Events (event_id, pr_description)
            VALUES (?, ?)
            """;

        Date eventDate = Date.valueOf(call.getEventDate());

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                long eventId;

                try (PreparedStatement stmt = conn.prepareStatement(
                        eventSql, Statement.RETURN_GENERATED_KEYS)) {
                    stmt.setString(1, call.getEventType()); // PR
                    stmt.setDate(2, eventDate);
                    stmt.executeUpdate();

                    try (ResultSet keys = stmt.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("No event ID was generated.");
                        }
                        eventId = keys.getLong(1);
                    }
                }

                try (PreparedStatement stmt = conn.prepareStatement(prSql)) {
                    stmt.setLong(1, eventId);
                    stmt.setString(2, call.getPRDescription());
                    stmt.executeUpdate();
                }

                conn.commit();
            } catch (SQLException e) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }
}