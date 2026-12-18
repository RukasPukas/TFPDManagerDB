package events;
import application.DatabaseConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class TrainingRepository 
 {

    public static long saveTrainingEvent(TrainingCall call) throws SQLException {
        String eventSql = """
            INSERT INTO events (event_type, event_date)
            VALUES (?, ?)
            """;

        String trainingSql = """
            INSERT INTO training_events (
                event_id, training_type, duration_hours, call_lead, additional_personnel
            ) VALUES (?, ?, ?, ?, ?)
            """;

        Date eventDate = Date.valueOf(call.getEventDate()); // yyyy-MM-dd

        try (Connection conn = DatabaseConnection.getConnection())
        {
            conn.setAutoCommit(false);

            try {
                long eventId;

                // 1. Save the shared fields and get the ID MySQL assigned.
                try (PreparedStatement stmt = conn.prepareStatement(
                        eventSql, Statement.RETURN_GENERATED_KEYS)) {
                    stmt.setString(1, call.getEventType());
                    stmt.setDate(2, eventDate);
                    stmt.executeUpdate();

                    try (ResultSet keys = stmt.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("No event ID was generated.");
                        }
                        eventId = keys.getLong(1);
                    }
                }

                // 2. Save the training fields under that same ID.
                try (PreparedStatement stmt = conn.prepareStatement(trainingSql)) {
                    stmt.setLong(1, eventId);
                    stmt.setString(2, call.getTrainingType());
                    stmt.setFloat(3, call.getCallTime());
                    stmt.setString(4, call.getCallLead());
                    stmt.setString(5, call.getAdditionalPersonnel());

                    stmt.executeUpdate();
                }

                conn.commit();
                return eventId;
            } 
            catch (SQLException | RuntimeException e) 
            {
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