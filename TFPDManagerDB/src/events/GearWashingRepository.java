package events;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import application.DatabaseConnection;

public class GearWashingRepository 
{
	public static void saveGearWashRecord(GearWashingCall call) throws SQLException 
	{
        String gearWashSQL = """
        					INSERT INTO gearwashing (submittedBy, washDate, gearWashReason, gearWashDescription) VALUES (?, ?, ?, ?)
        					""";
        
        try (Connection conn = DatabaseConnection.getConnection())
        {
        	conn.setAutoCommit(false);
        	
            try (PreparedStatement stmt = conn.prepareStatement(gearWashSQL)) {
                stmt.setString(1, call.getSubmittingUser());
                stmt.setDate(2, java.sql.Date.valueOf(call.getGearWashDate()));
                stmt.setString(3, call.getGearWashReason());
                stmt.setString(4, call.getGearWashDescription());

                stmt.executeUpdate();
            }
        	
        	conn.commit();
        }

	}
	
}
