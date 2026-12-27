package application;

import application.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EventListRepository
{
	
	public record EventListItem(long eventId, String eventType,
		    String eventDate, String runYear, String runNumber,
		    String prDescription, String trainingType)
		{
		
		    @Override
		    public String toString()
		    {
		    	String formattedDate = LocalDate.parse(eventDate)
		    		    .format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
		    	
		        return "#" + eventId + " | " + eventType + " | " + formattedDate
		            + (runNumber != null ? " | Run #" + runYear + "-" + runNumber : "")
		            + (prDescription != null ? " | " + prDescription : "")
		            + (trainingType != null ? " | " + trainingType : "");
		    }
		}
	

	
    public static List<EventListItem> getEvents() throws SQLException
    {
    	String sql = """
    		    SELECT e.event_id, e.event_type, e.event_date,
    		           COALESCE(ems.run_number_year, fire.run_number_year) AS run_number_year,
    		           COALESCE(ems.run_number, fire.run_number) AS run_number,
    		           pr.pr_description,
    		           tr.training_type
    		    FROM events e
    		    LEFT JOIN ems_runs ems ON e.event_id = ems.event_id
    		    LEFT JOIN fire_runs fire ON e.event_id = fire.event_id
    		    LEFT JOIN pr_events pr ON e.event_id = pr.event_id
    		    LEFT JOIN training_events tr ON e.event_id = tr.event_id
    		    ORDER BY e.event_id DESC
    		    LIMIT 100
    		    """;
    	
        List<EventListItem> events = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery())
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

        return events;
    }
}