package universal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import application.DatabaseConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PopulateLists 
{
	public static ObservableList<String> selectEMSCalltype() throws SQLException
	{
	    ObservableList<String> selectableEMSCallTypes =  FXCollections.observableArrayList();


		    
	        String emsCallTypesSQL = """
	                SELECT type_of_call
	                FROM emscalltypes
	                WHERE type_of_call IS NOT NULL
	                ORDER BY type_of_call ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(emsCallTypesSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableEMSCallTypes.add(results.getString("type_of_call"));
	                }
	            }
	        }

	    return selectableEMSCallTypes;
	}
	
	public static ObservableList<String> selectableDestinationsService() throws SQLException
	{
	    ObservableList<String> selectableDestinations =  FXCollections.observableArrayList();


		    
	        String findDestinationsSql = """
	                SELECT destinationName
	                FROM destinations
	                WHERE destinationName IS NOT NULL
	                ORDER BY destinationName ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(findDestinationsSql)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableDestinations.add(results.getString("destinationName"));
	                }
	            }
	        }

	    return selectableDestinations;
	}
	
	
	public static ObservableList<String> populateEMSMAService() throws SQLException
	{
	    ObservableList<String> selectableEMSMA =  FXCollections.observableArrayList();


		    
	        String emsMASQL = """
	                SELECT emsMADepartments
	                FROM emsma
	                WHERE emsMADepartments IS NOT NULL
	                ORDER BY emsMADepartments ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(emsMASQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableEMSMA.add(results.getString("emsMADepartments"));
	                }
	            }
	        }

	    return selectableEMSMA;
	}
	
	public static ObservableList<String> populateEMSCallTypes() throws SQLException
	{
	    ObservableList<String> selectableEMSCallTypes =  FXCollections.observableArrayList();


		    
	        String emsCallTypeSQL = """
	                SELECT type_of_call
	                FROM emscalltypes
	                WHERE type_of_call IS NOT NULL
	                ORDER BY type_of_call ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(emsCallTypeSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableEMSCallTypes.add(results.getString("type_of_call"));
	                }
	            }
	        }

	    return selectableEMSCallTypes;
	}
	
	
	public static ObservableList<String> emsUsers() throws SQLException
	{
	    ObservableList<String> selectableEMSUsers =  FXCollections.observableArrayList();


		    
	        String findUserSql = """
	                SELECT userName
	                FROM users
	                WHERE userSecurityLevel IN (1, 2, 5, 6, 7, 8, 9)
	                ORDER BY SUBSTRING(userName, 2) ASC
	                """;
	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(findUserSql)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableEMSUsers.add(results.getString("userName"));
	                }
	            }
	        }

	    return selectableEMSUsers;

	}
	
	
	public static ObservableList<String> allPersonell() throws SQLException
	{
	    ObservableList<String> allPersonellAvailable =  FXCollections.observableArrayList();


		    
	        String findUserSql = """
	                SELECT userName
	                FROM users
	                WHERE userSecurityLevel IN (1, 2, 3, 4, 5, 6, 7, 8, 9)
	                ORDER BY SUBSTRING(userName, 2) ASC
	                """;
	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(findUserSql)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	allPersonellAvailable.add(results.getString("userName"));
	                }
	            }
	        }

	    return allPersonellAvailable;

	}
	
	public static ObservableList<String> policeDepartmentsService() throws SQLException
	{
	    ObservableList<String> selectablePDs =  FXCollections.observableArrayList();


		    
	        String pDepartmentsSQL = """
	                SELECT departmentName
	                FROM policedepartments
	                WHERE departmentName IS NOT NULL
	                ORDER BY departmentName ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(pDepartmentsSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectablePDs.add(results.getString("departmentName"));
	                }
	            }
	        }

	    return selectablePDs;
	}
	
	public static ObservableList<String> selectDispositionsService() throws SQLException
	{
	    ObservableList<String> selectableDispositions =  FXCollections.observableArrayList();


		    
	        String dispositionTypesSQL = """
	                SELECT dispositionType
	                FROM dispositions
	                WHERE dispositionType IS NOT NULL
	                ORDER BY dispositionType ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(dispositionTypesSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableDispositions.add(results.getString("dispositionType"));
	                }
	            }
	        }

	    return selectableDispositions;
	}
	
	public static ObservableList<String> fireDisposition() throws SQLException
	{
	    ObservableList<String> selectableDispositions =  FXCollections.observableArrayList();


		    
	        String dispositionTypesSQL = """
	                SELECT fireDisposition
	                FROM firedispositions
	                WHERE fireDisposition IS NOT NULL
	                ORDER BY fireDisposition ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(dispositionTypesSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableDispositions.add(results.getString("fireDisposition"));
	                }
	            }
	        }

	    return selectableDispositions;
	}

	public static ObservableList<String> fdListsService() throws SQLException
	{
	    ObservableList<String> selectableFDs =  FXCollections.observableArrayList();


		    
	        String fdSQL = """
	                SELECT fdName
	                FROM firedepartments
	                WHERE fdName IS NOT NULL
	                ORDER BY fdName ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(fdSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableFDs.add(results.getString("fdName"));
	                }
	            }
	        }

	    return selectableFDs;
	}
	
	public static ObservableList<String> departmentVehicles() throws SQLException
	{
	    ObservableList<String> seletableVehicles =  FXCollections.observableArrayList();


		    
	        String fdSQL = """
	                SELECT vehicleName
	                FROM fdvehicles
	                WHERE vehicleName IS NOT NULL
	                ORDER BY vehicleName ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(fdSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	seletableVehicles.add(results.getString("vehicleName"));
	                }
	            }
	        }

	    return seletableVehicles;
	}
	
	public static ObservableList<String> mainTrainingTypes() throws SQLException
	{
	    ObservableList<String> selectableMainTrainingTypes =  FXCollections.observableArrayList();


		    
	        String mainTrainingSQL = """
	                SELECT mainTrainingTypes
	                FROM maintrainingtypes
	                WHERE mainTrainingTypes IS NOT NULL
	                ORDER BY mainTrainingTypes ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(mainTrainingSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableMainTrainingTypes.add(results.getString("mainTrainingTypes"));
	                }
	            }
	        }

	    return selectableMainTrainingTypes;
	}
	
	public static ObservableList<String> gearWashReasons() throws SQLException
	{
	    ObservableList<String> selectableGearWashReasons =  FXCollections.observableArrayList();


		    
	        String gearWashReasonsSQL = """
	                SELECT washingReason
	                FROM gearwashreasons
	                WHERE washingReason IS NOT NULL
	                ORDER BY washingReason ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(gearWashReasonsSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableGearWashReasons.add(results.getString("washingReason"));
	                }
	            }
	        }

	    return selectableGearWashReasons;
	}
	
	public static ObservableList<String> PRLocationService() throws SQLException
	{
	    ObservableList<String> selectablePRLocations =  FXCollections.observableArrayList();


		    
	        String PRLocationSQL = """
	                SELECT locationName
	                FROM prLocations
	                WHERE locationName IS NOT NULL
	                ORDER BY locationName ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(PRLocationSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectablePRLocations.add(results.getString("locationName"));
	                }
	            }
	        }

	    return selectablePRLocations;
	}
	
	public static Set<String> getGearWashingRecipients() throws SQLException {
	    String sql = "SELECT userName FROM users WHERE gearWashEmail = TRUE";
	    Set<String> recipients = new HashSet<>();

	    try (Connection conn = DatabaseConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {
	        while (rs.next()) {
	            recipients.add(rs.getString("userName"));
	        }
	    }

	    return recipients;
	}
	
	public static void saveGearWashingRecipients(List<String> selectedUsers)
	        throws SQLException {
	    String sql = "UPDATE users SET gearWashEmail = FALSE";

	    if (!selectedUsers.isEmpty()) {
	        String placeholders = String.join(", ",
	                Collections.nCopies(selectedUsers.size(), "?"));
	        sql = "UPDATE users SET gearWashEmail = (userName IN ("
	                + placeholders + "))";
	    }

	    try (Connection conn = DatabaseConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        for (int i = 0; i < selectedUsers.size(); i++) {
	            stmt.setString(i + 1, selectedUsers.get(i));
	        }
	        stmt.executeUpdate();
	    }
	}
	
	public static Set<String> getDailyLogRecipients() throws SQLException {
	    String sql = "SELECT userName FROM users WHERE dailyLogEmail = TRUE";
	    Set<String> recipients = new HashSet<>();

	    try (Connection conn = DatabaseConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {
	        while (rs.next()) {
	            recipients.add(rs.getString("userName"));
	        }
	    }

	    return recipients;
	}
	
	public static void saveDailyLogRecipients(List<String> selectedUsers)
	        throws SQLException {
	    String sql = "UPDATE users SET dailyLogEmail = FALSE";

	    if (!selectedUsers.isEmpty()) {
	        String placeholders = String.join(", ",
	                Collections.nCopies(selectedUsers.size(), "?"));
	        sql = "UPDATE users SET dailyLogEmail = (userName IN ("
	                + placeholders + "))";
	    }

	    try (Connection conn = DatabaseConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {
	        for (int i = 0; i < selectedUsers.size(); i++) {
	            stmt.setString(i + 1, selectedUsers.get(i));
	        }
	        stmt.executeUpdate();
	    }
	}
	
	public static ObservableList<String> workHourTypes() throws SQLException
	{
	    ObservableList<String> selectableWorkTypes =  FXCollections.observableArrayList();


		    
	        String workTypesSQL = """
	                SELECT type_of_work
	                FROM worktypes
	                WHERE type_of_work IS NOT NULL
	                ORDER BY type_of_work ASC
	                """;

	        
	        try (Connection connection = DatabaseConnection.getConnection(); 
	        		PreparedStatement checkStatement = connection.prepareStatement(workTypesSQL)) 
	        {


	            
	            try (ResultSet results = checkStatement.executeQuery())
	            {
	                while (results.next())
	                {
	                	selectableWorkTypes.add(results.getString("type_of_work"));
	                }
	            }
	        }

	    return selectableWorkTypes;
	}
}
