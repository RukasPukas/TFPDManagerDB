package events;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalTime;

import application.DatabaseConnection;

public class FireRepository {

    public static long saveFireCall(FireCall call) throws SQLException {
        String eventSql = """
            INSERT INTO events (event_type, event_date)
            VALUES (?, ?)
            """;

        String fireSql = """
            INSERT INTO fire_runs (
                event_id, run_number_year, run_number, call_time,
                apparatus, call_lead, additional_personnel,
                mutual_aid_given_received, mutual_aid_source,
                pd_request, pd_request_source, disposition
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        Date eventDate = Date.valueOf(call.getEventDate());
        int hhmm = call.getCallTime();
        Time callTime = Time.valueOf(LocalTime.of(hhmm / 100, hhmm % 100));

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);

            try {
                long eventId;

                try (PreparedStatement stmt = conn.prepareStatement(
                        eventSql, Statement.RETURN_GENERATED_KEYS)) {
                    stmt.setString(1, call.getEventType()); // FIRE
                    stmt.setDate(2, eventDate);
                    stmt.executeUpdate();

                    try (ResultSet keys = stmt.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("No event ID was generated.");
                        }
                        eventId = keys.getLong(1);
                    }
                }

                try (PreparedStatement stmt = conn.prepareStatement(fireSql)) {
                    stmt.setLong(1, eventId);
                    stmt.setString(2, call.getRunNumberYear());
                    stmt.setString(3, call.getRunNumber());
                    stmt.setTime(4, callTime);
                    stmt.setString(5, call.getApparatus());
                    stmt.setString(6, call.getCallLead());
                    stmt.setString(7, call.getAdditionalPersonnel());
                    stmt.setString(8, call.getMutualAidGivenReceived());
                    stmt.setString(9, call.getMutualAidSource());
                    stmt.setString(10, call.getPdRequest());
                    stmt.setString(11, call.getPdRequestSource());
                    stmt.setString(12, call.getDisposition());
                    stmt.executeUpdate();
                }

                conn.commit();
                return eventId;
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