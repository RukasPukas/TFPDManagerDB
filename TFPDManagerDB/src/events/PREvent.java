package events;

import java.sql.SQLException;
import java.time.LocalDate;

import application.UserOptionsHub;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.ChangeRecorderService;
import universal.PopulateLists;
import universal.Styling;

public class PREvent 
{
	public static void prEventInitializer(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene) throws SQLException
	{
		mainArea.getChildren().clear();
		UserOptionsHub.setUpUserOptionVBox(mainArea, navBar, root, scene);
		
		
		//main VBox
	    VBox PRMainArea = new VBox();
	    PRMainArea.setSpacing(20);
	    PRMainArea.setPadding(new Insets(10));
	    
	    //Fire Event Header Text
		Text PREventHeader = new Text("Add PR Event Record:");
		PREventHeader.setFill(Styling.PRGradient());
		PREventHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
		
        Text prLocationPrompt = new Text("Select PR Location:");
        prLocationPrompt.setFill(Styling.PRGradient());
        prLocationPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));

        //ToDo
		ObservableList<String> prLocations = PopulateLists.PRLocationService();
		ComboBox<String> PrLocationComboBox = new ComboBox<>(prLocations);
		PrLocationComboBox.getSelectionModel().clearSelection();
		PrLocationComboBox.setPromptText("Select Location:");
		PrLocationComboBox.setMaxWidth(300);
		PrLocationComboBox.setCursor(Cursor.HAND);
		PrLocationComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
		
        Text PRDatePrompt = new Text("Select Date of PR Event:");
        PRDatePrompt.setFill(Styling.PRGradient());
        PRDatePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        
        
        DatePicker eventDatePicker = new DatePicker();
        eventDatePicker.getEditor().setFont(Font.font("Menlo", FontWeight.BOLD, 14));
		


		//Training Submission area
 		VBox PRSubmitBox = new VBox();
 		PRSubmitBox.setAlignment(Pos.CENTER);
 		
 		Button prSubmitButton = new Button("Submit");
 		PRSubmitBox.setMargin(prSubmitButton, new Insets(0, 0, 20, 0));
 		prSubmitButton.setOnMouseClicked(event -> 
 		{
		//--------------------------------------------------------------------------------SUBMISSION SECTION---------------------------------------------------------------------------	
		    if (eventDatePicker.getValue() == null)
		    {
		        new Alert(Alert.AlertType.ERROR, "Select an event date.").showAndWait();
		        return;
		    }
		    LocalDate selectedDate = eventDatePicker.getValue();
		    String eventDate = selectedDate.toString();
		    
	    	String eventLocationSelection = PrLocationComboBox.getSelectionModel().getSelectedItem();
	    	if (eventLocationSelection == null)
	    	{
	    	    new Alert(Alert.AlertType.ERROR, "Select a PR Location.").showAndWait();
	    	    return;
	    	}
	    	
	    	//--------------------------------Console Printout
	    	System.out.println();
	    	System.out.println("------------------------------------------PR Event Information----------------------------------------------------");
	    	System.out.println("Date of PR Event: " + eventDate);
	    	System.out.println("Event Location: " + eventLocationSelection);
	    	
	    	PRCall call = new PRCall(eventDate, eventLocationSelection);
	    	try 
	    	{
				PRRepository.savePRRecord(call);
				String eventInformation = enteredUsername + " has submitted a new PR event for the date of: " + eventDate + " at the location of: " + eventLocationSelection;
				ChangeRecorderService.logChange(enteredUsername, eventInformation);
				new Alert(Alert.AlertType.INFORMATION, "PR Event recored to the database.").showAndWait();
				EventHub.eventHubInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
				
			} 
	    	catch (SQLException e) 
	    	{
	    		new Alert(Alert.AlertType.ERROR, "Failed to save to PR record to database.").showAndWait();
				e.printStackTrace();
			}
	    	
	    	

		    
		    
		//--------------------------------------------------------------------------------SUBMISSION SECTION---------------------------------------------------------------------------	
 		});
 		
 		Button goBackButton = new Button("Go Back");
 		PRSubmitBox.setMargin(goBackButton, new Insets(20, 0, 20, 0));
 		goBackButton.setOnMouseClicked(event -> 
		{
			 
			
				System.out.println(enteredUsername + " backed out of add PR log.");
				EventHub.eventHubInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
		});
 		
 		PRMainArea.getChildren().add(PREventHeader);
 		PRMainArea.getChildren().add(prLocationPrompt);
 		PRMainArea.getChildren().add(PrLocationComboBox);
 		PRMainArea.getChildren().add(PRDatePrompt);
 		PRMainArea.getChildren().add(eventDatePicker);
		PRMainArea.getChildren().add(PRSubmitBox);
		
 		
		PRSubmitBox.getChildren().add(prSubmitButton);
		PRSubmitBox.getChildren().add(goBackButton);
        
		
		
		for (javafx.scene.Node node : PRSubmitBox.getChildren()) 
		{
			
		    if (node instanceof Button button) 
		    {
		        button.setPrefHeight(50);
		        button.setPrefWidth(300);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
		        button.setTextFill(Color.WHITE);
		        button.setStyle("-fx-background-color: #b05dd4;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #c166e8");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #b05dd4;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #8a49a6;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #c166e8;");});
		        button.setCursor(Cursor.HAND);
	    	}
		    
		}
		

		
	    ScrollPane prInformationScroll = new ScrollPane(PRMainArea);
	    prInformationScroll.setFitToWidth(true);

	    VBox.setVgrow(prInformationScroll,Priority.ALWAYS);
	    
	    mainArea.getChildren().add(prInformationScroll);
		
	}
}
