package universal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import application.DatabaseConnection;
import javafx.scene.control.Alert;

public class ChangeRecorderService 
{
	public static void logChange(String userMakingChange, String description) throws SQLException
	{ 
	        String sql = """
	                INSERT INTO changetracker
	                (userName, changeDescription)
	                VALUES (?, ?)
	                """;

	        try (Connection connection =DatabaseConnection.getConnection(); PreparedStatement insertStatement = connection.prepareStatement(sql))
	        {
	            insertStatement.setString(1, userMakingChange);
	            insertStatement.setString(2, description);

	            System.out.println(
	                    "Adding information to change log..."
	            );

	            int rowsAdded =
	                    insertStatement.executeUpdate();

	            System.out.println(
	                    "Rows added: " + rowsAdded
	            );
	        }
	    }
	
}
