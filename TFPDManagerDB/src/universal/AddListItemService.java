package universal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import application.DatabaseConnection;
import javafx.scene.control.Alert;

public class AddListItemService 
{
	public static void itemAdder(String columnToEdit, String tableToEdit, String enteredText) throws SQLException
	{
		
	    String checkSql =
	            "SELECT " + columnToEdit +
	            " FROM " + tableToEdit +
	            " WHERE " + columnToEdit + " = ? LIMIT 1";
	    
	    String sql =
	    		"INSERT INTO " + tableToEdit + " (" + columnToEdit + ") VALUES (?)";
	
	    try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement checkStatement = connection.prepareStatement(checkSql))
	    {
	    	 checkStatement.setString(1, enteredText);

	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                if (results.next())
	                {
	                    System.out.println(enteredText + " already exists.");
	    				Alert alreadyExists = new Alert(Alert.AlertType.ERROR);
	    				alreadyExists.setTitle("This item already exists. ");
	    				alreadyExists.setHeaderText("Please do not add duplicate items.");
	    				alreadyExists.showAndWait();
	                    return;
	                }
	            }
	            
	            try (PreparedStatement insertStatement = connection.prepareStatement(sql))
	            {
	            	insertStatement.setString(1, enteredText);

	            System.out.println("Attempting addition of: " + enteredText);

	            int rowsAdded = insertStatement.executeUpdate();

	            System.out.println("Rows added: " + rowsAdded);
	            }
	    }

	    
	}
}
