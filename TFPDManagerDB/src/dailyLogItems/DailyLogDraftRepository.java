package dailyLogItems;

import application.DatabaseConnection;
import application.EventListRepository.EventListItem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DailyLogDraftRepository
{
    public static void saveDraft(DailyLogData log) throws SQLException
    {
        String deleteSql = """
            DELETE FROM daily_log_drafts
            WHERE entered_username = ?
            """;

        String draftSql = """
            INSERT INTO daily_log_drafts
            (entered_username, log_date, notes)
            VALUES (?, ?, ?)
            """;

        String workerSql = """
            INSERT INTO daily_log_draft_workers
            (entered_username, worker_name, work_type,
             start_time, end_time, total_hours)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        String eventSql = """
            INSERT INTO daily_log_draft_events
            (entered_username, event_id)
            VALUES (?, ?)
            """;

        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HHmm");

        try (Connection conn = DatabaseConnection.getConnection())
        {
            conn.setAutoCommit(false);
            

            try
            {
                try (PreparedStatement stmt = conn.prepareStatement("""
                        SELECT submission_status FROM daily_log_drafts
                        WHERE entered_username = ? FOR UPDATE
                        """))
                    {
                        stmt.setString(1, log.enteredUsername());

                        try (ResultSet rs = stmt.executeQuery())
                        {
                            if (rs.next() && !"DRAFT".equals(rs.getString("submission_status")))
                            {
                                throw new SQLException(
                                    "Hours already recorded. Finish the pending submission first.");
                            }
                        }
                    }
                // 1. Delete the user's previous draft.
                try (PreparedStatement stmt = conn.prepareStatement(deleteSql))
                {
                    stmt.setString(1, log.enteredUsername());
                    stmt.executeUpdate();
                }

                // 2. Save the new date and notes.
                try (PreparedStatement stmt = conn.prepareStatement(draftSql))
                {
                    stmt.setString(1, log.enteredUsername());
                    stmt.setDate(2, log.logDate() == null ? null : Date.valueOf(log.logDate()));
                    stmt.setString(3, log.notes());
                    stmt.executeUpdate();
                }

                // 3. Save all workers in the current draft.
                try (PreparedStatement stmt = conn.prepareStatement(workerSql))
                {
                    for (ShiftWorkerRecord worker : log.workers())
                    {
                        stmt.setString(1, log.enteredUsername());
                        stmt.setString(2, worker.worker());
                        stmt.setString(3, worker.workType());
                        stmt.setTime(4, Time.valueOf(LocalTime.parse(worker.startTime(), timeFormat)));
                        stmt.setTime(5, Time.valueOf(LocalTime.parse(worker.endTime(), timeFormat)));
                        stmt.setDouble(6, worker.totalHours());
                        stmt.executeUpdate();
                    }
                }

                // 4. Save all selected event IDs.
                try (PreparedStatement stmt = conn.prepareStatement(eventSql))
                {
                    for (EventListItem event : log.events())
                    {
                        stmt.setString(1, log.enteredUsername());
                        stmt.setLong(2, event.eventId());
                        stmt.executeUpdate();
                    }
                }

                conn.commit();
            }
            catch (SQLException | RuntimeException e)
            {
                try
                {
                    conn.rollback();
                }
                catch (SQLException rollbackError)
                {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }
    
    public static DailyLogData loadDraft(String enteredUsername) throws SQLException
    {
        String draftSql = """
            SELECT log_date, notes FROM daily_log_drafts
            WHERE entered_username = ?
            """;

        String workerSql = """
            SELECT * FROM daily_log_draft_workers
            WHERE entered_username = ?
            ORDER BY id
            """;

        String eventSql = """
            SELECT e.event_id, e.event_type, e.event_date,
                   COALESCE(ems.run_number_year, fire.run_number_year) AS run_number_year,
                   COALESCE(ems.run_number, fire.run_number) AS run_number,
                   pr.pr_description, tr.training_type
            FROM daily_log_draft_events d
            JOIN events e ON d.event_id = e.event_id
            LEFT JOIN ems_runs ems ON e.event_id = ems.event_id
            LEFT JOIN fire_runs fire ON e.event_id = fire.event_id
            LEFT JOIN pr_events pr ON e.event_id = pr.event_id
            LEFT JOIN training_events tr ON e.event_id = tr.event_id
            WHERE d.entered_username = ?
            ORDER BY e.event_id DESC
            """;

        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HHmm");

        try (Connection conn = DatabaseConnection.getConnection())
        {
            conn.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ);
            conn.setAutoCommit(false);

            try
            {
                LocalDate logDate;
                String notes;
                List<ShiftWorkerRecord> workers = new ArrayList<>();
                List<EventListItem> events = new ArrayList<>();

                // Retrieve the date and notes.
                try (PreparedStatement stmt = conn.prepareStatement(draftSql))
                {
                    stmt.setString(1, enteredUsername);

                    try (ResultSet rs = stmt.executeQuery())
                    {
                        if (!rs.next())
                        {
                            conn.commit();
                            return null;
                        }

                        Date date = rs.getDate("log_date");
                        logDate = date == null ? null : date.toLocalDate();
                        notes = rs.getString("notes");
                    }
                }

                // Retrieve the saved workers.
                try (PreparedStatement stmt = conn.prepareStatement(workerSql))
                {
                    stmt.setString(1, enteredUsername);

                    try (ResultSet rs = stmt.executeQuery())
                    {
                        while (rs.next())
                        {
                            workers.add(new ShiftWorkerRecord(
                                rs.getString("worker_name"),
                                rs.getString("work_type"),
                                rs.getTime("start_time").toLocalTime().format(timeFormat),
                                rs.getTime("end_time").toLocalTime().format(timeFormat),
                                rs.getDouble("total_hours")
                            ));
                        }
                    }
                }

                // Retrieve the saved events.
                try (PreparedStatement stmt = conn.prepareStatement(eventSql))
                {
                    stmt.setString(1, enteredUsername);

                    try (ResultSet rs = stmt.executeQuery())
                    {
                        while (rs.next())
                        {
                            events.add(new EventListItem(
                                rs.getLong("event_id"),
                                rs.getString("event_type"),
                                rs.getString("event_date"),
                                rs.getString("run_number_year"),
                                rs.getString("run_number"),
                                rs.getString("pr_description"),
                                rs.getString("training_type")
                            ));
                        }
                    }
                }

                conn.commit();
                return new DailyLogData(enteredUsername, logDate, workers, events, notes);
            }
            catch (SQLException | RuntimeException e)
            {
                try
                {
                    conn.rollback();
                }
                catch (SQLException rollbackError)
                {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }
    
    public static void publishWorkHours(String username) throws SQLException
    {
        String lockSql = """
            SELECT submission_status FROM daily_log_drafts
            WHERE entered_username = ? FOR UPDATE
            """;

        String hoursSql = """
            INSERT INTO work_hours
            (work_date, worker_name, work_type, start_time,
             end_time, total_hours, submitted_by)
            SELECT d.log_date, w.worker_name, w.work_type,
                   w.start_time, w.end_time, w.total_hours,
                   d.entered_username
            FROM daily_log_draft_workers w
            JOIN daily_log_drafts d
                ON w.entered_username = d.entered_username
            WHERE d.entered_username = ?
            """;

        String statusSql = """
            UPDATE daily_log_drafts SET submission_status = 'HOURS_SAVED'
            WHERE entered_username = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection())
        {
            conn.setAutoCommit(false);

            try
            {
                try (PreparedStatement stmt = conn.prepareStatement(lockSql))
                {
                    stmt.setString(1, username);

                    try (ResultSet rs = stmt.executeQuery())
                    {
                        if (!rs.next())
                        {
                            throw new SQLException("No saved draft found.");
                        }

                        if (!"DRAFT".equals(rs.getString("submission_status")))
                        {
                            conn.commit();
                            return;
                        }
                    }
                }

                try (PreparedStatement stmt = conn.prepareStatement(hoursSql))
                {
                    stmt.setString(1, username);

                    if (stmt.executeUpdate() == 0)
                    {
                        throw new SQLException("No employee hours to record.");
                    }
                }

                try (PreparedStatement stmt = conn.prepareStatement(statusSql))
                {
                    stmt.setString(1, username);
                    stmt.executeUpdate();
                }

                conn.commit();
            }
            catch (SQLException | RuntimeException e)
            {
                try
                {
                    conn.rollback();
                }
                catch (SQLException rollbackError)
                {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }
    
    public static String getSubmissionStatus(String enteredUsername) throws SQLException
    {
        String sql = """
            SELECT submission_status FROM daily_log_drafts
            WHERE entered_username = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, enteredUsername);

            try (ResultSet rs = stmt.executeQuery())
            {
                return rs.next() ? rs.getString("submission_status") : null;
            }
        }
    }

    public static boolean changeSubmissionStatus(String enteredUsername,
            String previousStatus, String newStatus) throws SQLException
    {
        String sql = """
            UPDATE daily_log_drafts SET submission_status = ?
            WHERE entered_username = ? AND submission_status = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, newStatus);
            stmt.setString(2, enteredUsername);
            stmt.setString(3, previousStatus);
            return stmt.executeUpdate() == 1;
        }
    }

    public static void clearSubmittedDraft(String enteredUsername) throws SQLException
    {
        String sql = """
            DELETE FROM daily_log_drafts
            WHERE entered_username = ? AND submission_status = 'SENT'
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {
            stmt.setString(1, enteredUsername);
            stmt.executeUpdate();
        }
    }
    
}