package configureLists;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import application.DatabaseConnection;

public class DeleteListItemService{
	

		public static void itemRemover(String columnToEdit, String tableToEdit, String itemToDelete) throws SQLException
		{
		    String sql =
		            "DELETE FROM " + tableToEdit + " WHERE " + columnToEdit + " = ? LIMIT 1";
		
		    try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement = connection.prepareStatement(sql))
		    {
		        statement.setString(1, itemToDelete);
		        System.out.println("Attempting deletion of: " + itemToDelete);
		
		        int rowsDeleted = statement.executeUpdate();
		
		        System.out.println("Rows deleted: " + rowsDeleted);
		    }
		}
}