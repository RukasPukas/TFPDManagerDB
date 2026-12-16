package events;

import java.sql.SQLException;
import java.time.LocalDate;

import application.UserOptionsHub;
import jakarta.mail.MessagingException;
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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.PopulateLists;
import universal.Styling;

public class TurnoutGearWashRecord 
{
	public static void trainingEventInitalizer(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene) throws SQLException
	{
		mainArea.getChildren().clear();
		UserOptionsHub.setUpUserOptionVBox(mainArea, navBar, root, scene);
		
		
		//main VBox
	    VBox gearWashMainArea = new VBox();
	    gearWashMainArea.setSpacing(20);
	    gearWashMainArea.setPadding(new Insets(10));
	    
	    //Fire Event Header Text
		Text gearWashEventHeader = new Text("Add Gear Washing Record:");
		Styling.gearWashGradient();
		gearWashEventHeader.setFill(Styling.gearWashGradient());
		gearWashEventHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
		
        Text gearWashReasonPrompt = new Text("Select Gear Wash Reason:");
        gearWashReasonPrompt.setFill(Styling.gearWashGradient());
        gearWashReasonPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));

        
		ObservableList<String> gearWashTypes = PopulateLists.gearWashReasons();
		ComboBox<String> gearWashTypeComboBox = new ComboBox<>(gearWashTypes);
		gearWashTypeComboBox.getSelectionModel().clearSelection();
		gearWashTypeComboBox.setPromptText("Select Reason:");
		gearWashTypeComboBox.setMaxWidth(300);
		gearWashTypeComboBox.setCursor(Cursor.HAND);
		gearWashTypeComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
		
        Text gearWashDatePrompt = new Text("Select Date of Wash:");
        gearWashDatePrompt.setFill(Styling.gearWashGradient());
        gearWashDatePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        
        
        DatePicker eventDatePicker = new DatePicker();
        eventDatePicker.getEditor().setFont(Font.font("Menlo", FontWeight.BOLD, 14));
		
        Text gearCommentsPrompt = new Text("Comments to add about gear condition:");
        gearCommentsPrompt.setFill(Styling.gearWashGradient());
        gearCommentsPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        
		TextArea gearCommentTA = new TextArea();
		gearCommentTA.setEditable(true);
		gearCommentTA.prefWidthProperty().bind(mainArea.widthProperty().multiply(0.75));
		gearCommentTA.maxWidthProperty().bind(mainArea.widthProperty().multiply(0.75));
		gearCommentTA.setWrapText(true);
		gearCommentTA.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
		
		CheckBox notifyCB = new CheckBox("Send notification about this gear?");
		notifyCB.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
		notifyCB.setSelected(false);
		

		//Training Submission area
 		VBox gearWashSubmitBox = new VBox();
 		gearWashSubmitBox.setAlignment(Pos.CENTER);
 		
 		Button gearWashSubmitButton = new Button("Submit");
 		gearWashSubmitBox.setMargin(gearWashSubmitButton, new Insets(0, 0, 20, 0));
 		gearWashSubmitButton.setOnMouseClicked(event -> 
 		{
 			
		//----------------------------------------------------------------------------SUBMISSION SECTION---------------------------------------------------------------------
 			
		    if (eventDatePicker.getValue() == null)
		    {
		        new Alert(Alert.AlertType.ERROR, "Select an event date.").showAndWait();
		        return;
		    }
		    LocalDate selectedDate = eventDatePicker.getValue();
		    String eventDate = selectedDate.toString();
		    
	    	String gearWashReasonToReturn = gearWashTypeComboBox.getSelectionModel().getSelectedItem();
	    	if (gearWashReasonToReturn == null)
	    	{
	    	    new Alert(Alert.AlertType.ERROR, "Select a gear wash reason.").showAndWait();
	    	    return;
	    	}
	    	
	    	String gearWashDescriptionToReturn = gearCommentTA.getText().trim();
	    	if(gearWashDescriptionToReturn.isBlank())
	    	{
	    		  new Alert(Alert.AlertType.ERROR, "Please provide a brief description.").showAndWait();
		    	    return;
	    	}
	    	
	    	System.out.println();
	    	System.out.println("----------------------------------------Gear Wash Console Information-------------------------------------");
	    	System.out.println("Date of gear wash: " + eventDate);
	    	System.out.println("Reason for gear wash: " + gearWashReasonToReturn);
	    	System.out.println("Description: " + gearWashDescriptionToReturn);
	    	
	    	 GearWashingCall call = new GearWashingCall (enteredUsername, eventDate, gearWashReasonToReturn , gearWashDescriptionToReturn);
	    	 
		    	try 
		    	{
					GearWashingRepository.saveGearWashRecord(call);
				} 
		    	catch (SQLException e) 
		    	{
					new Alert(Alert.AlertType.ERROR, "Failed to add event data to gearwashing table..").showAndWait();
					e.printStackTrace();
					return;
				}
	    	
	    	if(notifyCB.isSelected())
	    	{
	    		try 
	    		{
	    			new GearWashEmailService(enteredUsername, gearWashReasonToReturn, gearWashDescriptionToReturn);
				} 
	    		catch (SQLException e) 
	    		{
					new Alert(Alert.AlertType.ERROR, "Failed to generate notfication email due to list populating error.").showAndWait();
					e.printStackTrace();
					
				}
	    		catch (MessagingException e)
	    		{
					new Alert(Alert.AlertType.ERROR, "Failed to generate notfication email.").showAndWait();
					e.printStackTrace();
				} 
	    		
	

	    	}

    		System.out.println("Gear Wash submission complete...");
    		new Alert(Alert.AlertType.INFORMATION, "Gear washing record recorded.").showAndWait();
			EventHub.eventHubInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
	    	
		//----------------------------------------------------------------------------SUBMISSION SECTION---------------------------------------------------------------------
 		});
 		
 		
 		Button goBackButton = new Button("Go Back");
 		gearWashSubmitBox.setMargin(goBackButton, new Insets(20, 0, 20, 0));
 		goBackButton.setOnMouseClicked(event -> 
		{
			 
			
				System.out.println(enteredUsername + " backed out of add gear wash log.");
				EventHub.eventHubInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
		});
 		
		gearWashMainArea.getChildren().add(gearWashEventHeader);
		gearWashMainArea.getChildren().add(gearWashReasonPrompt);
		gearWashMainArea.getChildren().add(gearWashTypeComboBox);
		gearWashMainArea.getChildren().add(gearWashDatePrompt);
		gearWashMainArea.getChildren().add(eventDatePicker);
		gearWashMainArea.getChildren().add(gearCommentsPrompt);
		gearWashMainArea.getChildren().add(gearCommentTA);
		gearWashMainArea.getChildren().add(notifyCB);
		gearWashMainArea.getChildren().add(gearWashSubmitBox);
		
 		
 		gearWashSubmitBox.getChildren().add(gearWashSubmitButton);
 		gearWashSubmitBox.getChildren().add(goBackButton);
        
		
		
		for (javafx.scene.Node node : gearWashSubmitBox.getChildren()) 
		{
			
		    if (node instanceof Button button) 
		    {
		        button.setPrefHeight(50);
		        button.setPrefWidth(300);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
		        button.setTextFill(Color.WHITE);
		        button.setStyle("-fx-background-color: #828782;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #949c95");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #828782;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #2f302f;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #828782;");});
		        button.setCursor(Cursor.HAND);
	    	}
		    
		}
		

		
	    ScrollPane gearWashInformationScroll = new ScrollPane(gearWashMainArea);
	    gearWashInformationScroll.setFitToWidth(true);

	    VBox.setVgrow(gearWashInformationScroll,Priority.ALWAYS);
	    
	    mainArea.getChildren().add(gearWashInformationScroll);
		
	}
	
}
