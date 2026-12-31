package dailyLogItems;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import application.EventListRepository;
import application.LandingPage;
import application.UserOptionsHub;
import application.EventListRepository.EventListItem;
import events.EventHub;
import events.PRCall;
import events.PRRepository;
import jakarta.mail.MessagingException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextArea;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.ChangeRecorderService;
import universal.PopulateLists;
import universal.Styling;

public class DailyLogGUI 
{
	public static void DailyLogVisual(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene) throws SQLException
	{
		mainArea.getChildren().clear();
		UserOptionsHub.setUpUserOptionVBox(mainArea, navBar, root, scene);
		
		
		//main VBox
	    VBox dailyLogMainArea = new VBox();
	    dailyLogMainArea.setSpacing(20);
	    dailyLogMainArea.setPadding(new Insets(10));
	    
	    //DailyLog Header
		Text dailyLogHeader = new Text("Daily Log");
		dailyLogHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
		dailyLogHeader.setFill(Color.WHITE);
	
		HBox headerBar = new HBox(dailyLogHeader);
		headerBar.setAlignment(Pos.CENTER_LEFT);
		headerBar.setPadding(new Insets(15, 20, 15, 20));
		headerBar.setStyle("-fx-background-color: linear-gradient(to right, #234C6B, #0e202e);" +
		                   "-fx-background-radius: 8;");

        Text datePickerLabel = new Text("For The Date Of:");
        datePickerLabel.setFill(Styling.logoGradient());
        datePickerLabel.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(datePickerLabel, new Insets(0, 0, 50, 0));
     
        DatePicker eventDatePicker = new DatePicker();
        eventDatePicker.getEditor().setFont(Font.font("Menlo", FontWeight.BOLD, 14));
		
        Text personnelPrompt = new Text("Personnel working:");
        personnelPrompt.setFill(Styling.logoGradient());
        personnelPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(personnelPrompt, new Insets(0, 0, 50, 0));
        
        HBox personnelBar = new HBox();
        personnelBar.setStyle("-fx-background-color: linear-gradient(to right, #234C6B, #0e202e);" +
                "-fx-background-radius: 8;");
        personnelBar.setPadding(new Insets(15, 20, 15, 20));
        
        ListView<ShiftWorkerRecord> personnelWorking = new ListView<>();
        personnelWorking.prefWidthProperty().bind(personnelBar.widthProperty().multiply(0.96));
        personnelWorking.setMaxWidth(Region.USE_PREF_SIZE);
        personnelWorking.setPrefHeight(150);
        

        personnelWorking.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        personnelWorking.setStyle(
                "-fx-selection-bar: #39414d;" +
                "-fx-selection-bar-non-focused: #22d4b0;" +
                "-fx-selection-bar-text: white;" +
                "-fx-font-family: 'Menlo';" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14px;"
        );
        

        personnelBar.getChildren().add(personnelWorking);
        
        HBox shiftButtonBox = new HBox();
        shiftButtonBox.setPrefWidth(Region.USE_PREF_SIZE);
        Button addWorkerButton = new Button("Add Personnel");
        shiftButtonBox.setAlignment(Pos.CENTER);
        shiftButtonBox.getChildren().add(addWorkerButton);
        shiftButtonBox.setSpacing(175);
		Button deleteWorkerButton = new Button ("Delete Selected");
		deleteWorkerButton.setOnAction(event -> {
			
		    List<Integer> selectedRows = new ArrayList<>(
		            personnelWorking.getSelectionModel().getSelectedIndices());

		        selectedRows.sort(Comparator.reverseOrder());

		        for (int index : selectedRows)
		        {
		            personnelWorking.getItems().remove(index);
		        }
		});
		shiftButtonBox.getChildren().add(deleteWorkerButton);
		
		addWorkerButton.setOnAction(event -> 
		{
			try
			{
				AddShiftWorkerGUI.ShiftWorkeGUIWindow(enteredUsername, userSecurityLevel, mainArea, navBar, personnelWorking);
			} catch (SQLException e)
			{
				Alert failToLoadUsers = new Alert(Alert.AlertType.ERROR);
				failToLoadUsers.setTitle("Error populating users from database. ");
				failToLoadUsers.setHeaderText("Please contact IT assistasnce at LukiSoft.");
				failToLoadUsers.showAndWait();
				e.printStackTrace();
				return;
				
			}
		});
		
		//event area
		
		Text addDailyEventsHeader = new Text("Events:");
		addDailyEventsHeader.setFill(Styling.logoGradient());
		addDailyEventsHeader.setFont(Font.font("Menlo",FontWeight.BOLD,18));
		
        HBox eventHeaderHBox = new HBox();
        eventHeaderHBox.setSpacing(350);
        eventHeaderHBox.setAlignment(Pos.CENTER);
        Text allAvailableEventsHeader = new Text("All Available Events:");
        allAvailableEventsHeader.setFill(Styling.logoGradient());
        allAvailableEventsHeader.setFont(Font.font("Menlo",FontWeight.BOLD,14));
        
        Text eventsToBeAddedHeader = new Text("Events For The Day:");
        eventsToBeAddedHeader.setFill(Styling.logoGradient());
        eventsToBeAddedHeader.setFont(Font.font("Menlo",FontWeight.BOLD,14));
		
        
        eventHeaderHBox.getChildren().addAll(allAvailableEventsHeader, eventsToBeAddedHeader);
		
		HBox eventHBox = new HBox();
		ListView<EventListItem> eventList = new ListView<>();
		eventList.setItems(FXCollections.observableArrayList(EventListRepository.getEvents()));
		eventList.setStyle("-fx-font-family: 'Menlo'; " + "-fx-font-size: 10px; " +  "-fx-font-weight: bold;");
		eventList.setCellFactory(list -> new ListCell<EventListItem>() 
		{
		    @Override
		    protected void updateItem(EventListItem item, boolean empty) 
		    {
		        super.updateItem(item, empty);
		        if (empty || item == null)
		        {
		            setText(null);
		            setStyle("");
		        } 
		        else {

		            String typeOfCall = item.eventType();
		            setText(item.toString());
		            if ("Fire".equalsIgnoreCase(typeOfCall)) 
		            {
		                setStyle("-fx-text-fill: #ff6b6b;");
		            } 
		            else if ("EMS".equalsIgnoreCase(typeOfCall))
		            {
		                setStyle("-fx-text-fill: #4dabf7;");
		            } 
		            else  if ("training".equalsIgnoreCase(typeOfCall))
		            {
		                setStyle("-fx-text-fill: #C5D126");
		 
		            }
		            else  if ("pr".equalsIgnoreCase(typeOfCall))
		            {
		                setStyle("-fx-text-fill: #D618CD");
		 
		            }
		            else   
		            {
		                setStyle("-fx-text-fill: #000000");
		 
		            }
		            
		        }
	        }
	    });
		ListView<EventListItem> selectedEventList = new ListView<>();
		selectedEventList.setStyle(eventList.getStyle());
		selectedEventList.setCellFactory(eventList.getCellFactory());

		eventList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		selectedEventList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

		eventHBox.setAlignment(Pos.CENTER);
		eventHBox.setSpacing(15);

		HBox.setHgrow(eventList, Priority.ALWAYS);
		HBox.setHgrow(selectedEventList, Priority.ALWAYS);

		eventHBox.getChildren().addAll(eventList, selectedEventList);
		
		//event Buttons
		HBox eventButtons = new HBox();
		Button addSelected = new Button("Add Selected");
		addSelected.setOnAction(event ->
		{
		    for (EventListItem item : eventList.getSelectionModel().getSelectedItems())
		    {
		        if (!selectedEventList.getItems().contains(item))
		        {
		            selectedEventList.getItems().add(item);
		        }
		    }
		});
		
		
		Button deleteSelected = new Button ("Remove Selected");
		deleteSelected.setOnAction(event -> {
			
		    List<Integer> selectedRows = new ArrayList<>(
		    		selectedEventList.getSelectionModel().getSelectedIndices());

		        selectedRows.sort(Comparator.reverseOrder());

		        for (int index : selectedRows)
		        {
		        	selectedEventList.getItems().remove(index);
		        }
		});
		eventButtons.setAlignment(Pos.CENTER);
		eventButtons.setSpacing(175);
		
		eventButtons.getChildren().addAll(addSelected,deleteSelected);
		
		//Notes area
		Text textHeader = new Text("Notes:");
		textHeader.setFill(Styling.logoGradient());
		textHeader.setFont(Font.font("Menlo",FontWeight.BOLD,18));
		
		TextArea dailyNotes = new TextArea();
		dailyNotes.setMaxWidth(Region.USE_PREF_SIZE);
		dailyNotes.setPrefHeight(500);

		
		HBox submissionHBox = new HBox();
		
		Button saveButton = new Button("Save");
		saveButton.setOnAction(event ->
		{
		    DailyLogData log = DailyLogData.gatherData(
		        enteredUsername,
		        eventDatePicker,
		        personnelWorking,
		        selectedEventList,
		        dailyNotes
		    );

		    try
		    {
		        DailyLogDraftRepository.saveDraft(log);

		        new Alert(Alert.AlertType.INFORMATION,
		            "Daily Log draft saved.").showAndWait();
		    }
		    catch (SQLException e)
		    {
		        new Alert(Alert.AlertType.ERROR,
		            "Failed to save Daily Log draft.").showAndWait();
		        e.printStackTrace();
		    }
		});
		Button loadButton = new Button("Load");
		loadButton.setOnAction(event ->
		{
		    try
		    {
		        DailyLogData log = DailyLogDraftRepository.loadDraft(enteredUsername);

		        if (log == null)
		        {
		            new Alert(Alert.AlertType.INFORMATION,
		                "No saved Daily Log draft found.").showAndWait();
		            return;
		        }

		        eventDatePicker.setValue(log.logDate());
		        personnelWorking.getItems().setAll(log.workers());
		        selectedEventList.getItems().setAll(log.events());
		        dailyNotes.setText(log.notes());
		    }
		    catch (SQLException e)
		    {
		        new Alert(Alert.AlertType.ERROR,
		            "Failed to load Daily Log draft.").showAndWait();
		        e.printStackTrace();
		    }
		});
		Button submitButton = new Button("Submit");
		// ------------------ DAILY LOG SUBMISSION ------------------

		submitButton.setOnAction(event ->
		{
			

	    		Alert submitConfirmation = new Alert(Alert.AlertType.CONFIRMATION,"Submit Daily Log?", ButtonType.YES, ButtonType.NO);

	    		submitConfirmation.setTitle("Submit daily Log");
	    		submitConfirmation.setHeaderText("Please check all information is filled correctly before submitting.");

	    			ButtonType response = submitConfirmation.showAndWait().orElse(null);

	    			if (response == null)
	    			{
	    			    return;
	    			}


	    	
	    			else if (response == ButtonType.YES)
	    			{
			    			    
			    			
				    boolean hoursRecorded = false;
				    boolean emailSent = false;
		
				    try
				    {
				        String status = DailyLogDraftRepository.getSubmissionStatus(enteredUsername);
		
				        // First submission: gather, validate, and publish hours.
				        if (status == null || "DRAFT".equals(status))
				        {
				            DailyLogData log = DailyLogData.gatherData(
				                enteredUsername, eventDatePicker, personnelWorking,
				                selectedEventList, dailyNotes);
		
				            if (log.logDate() == null)
				            {
				                new Alert(Alert.AlertType.ERROR,
				                    "Select a Daily Log date.").showAndWait();
				                return;
				            }
		
				            if (log.workers().isEmpty())
				            {
				                new Alert(Alert.AlertType.ERROR,
				                    "Add at least one employee.").showAndWait();
				                return;
				            }
		
				            DailyLogDraftRepository.saveDraft(log);
				            DailyLogDraftRepository.publishWorkHours(enteredUsername);
				        }
		
				        hoursRecorded = true;
				        status = DailyLogDraftRepository.getSubmissionStatus(enteredUsername);
		
				        if ("SENDING".equals(status))
				        {
				            new Alert(Alert.AlertType.WARNING,
				                "Work hours are recorded, but the previous email attempt " +
				                "is in progress or unconfirmed. Contact IT before retrying.")
				                .showAndWait();
				            return;
				        }
		
				        // If the previous email failed, retry only the email.
				        if ("EMAIL_FAILED".equals(status))
				        {
				            Alert retryAlert = new Alert(Alert.AlertType.CONFIRMATION,
				                "Hours are already recorded. Have you verified that the " +
				                "previous email did not reach recipients? Retry email only?",
				                ButtonType.YES, ButtonType.NO);
		
				            if (retryAlert.showAndWait().orElse(ButtonType.NO) != ButtonType.YES)
				            {
				                return;
				            }
				        }
		
				        // Send the saved Daily Log, not the potentially edited form.
				        if (!"SENT".equals(status))
				        {
				            DailyLogData savedLog = DailyLogDraftRepository.loadDraft(enteredUsername);
		
				            if (savedLog == null)
				            {
				                throw new SQLException("Saved Daily Log not found.");
				            }
		
				            if (!DailyLogDraftRepository.changeSubmissionStatus(
				                    enteredUsername, status, "SENDING"))
				            {
				                new Alert(Alert.AlertType.WARNING,
				                    "Submission status changed. Please reload.").showAndWait();
				                return;
				            }
		
				            try
				            {
				                DailyLogEmailService.sendDailyLog(savedLog);
				                emailSent = true;
				            }
				            catch (SQLException | MessagingException | RuntimeException e)
				            {
				                try
				                {
				                    DailyLogDraftRepository.changeSubmissionStatus(
				                        enteredUsername, "SENDING", "EMAIL_FAILED");
				                }
				                catch (SQLException statusError)
				                {
				                    e.addSuppressed(statusError);
				                }
		
				                try
				                {
				                    ChangeRecorderService.logChange(enteredUsername,
				                        "Daily Log for " + savedLog.logDate() +
				                        ": work hours recorded, email delivery not confirmed.");
				                }
				                catch (SQLException logError)
				                {
				                    e.addSuppressed(logError);
				                }
		
				                e.printStackTrace();
		
				                new Alert(Alert.AlertType.WARNING,
				                    "Employee work hours have been recorded successfully, " +
				                    "but Daily Log email delivery could not be confirmed. " +
				                    "The draft has been retained.").showAndWait();
				                return;
				            }
		
				            if (!DailyLogDraftRepository.changeSubmissionStatus(
				                    enteredUsername, "SENDING", "SENT"))
				            {
				                throw new SQLException("Could not finalize email status.");
				            }
				        }
				        else
				        {
				            emailSent = true;
				        }
		
				        // Both hours and email succeeded. Clear the saved draft.
				        DailyLogDraftRepository.clearSubmittedDraft(enteredUsername);
		
				        new Alert(Alert.AlertType.INFORMATION,
				            "Daily Log submitted successfully. Work hours recorded and email sent.")
				            .showAndWait();
		
				        eventDatePicker.setValue(null);
				        personnelWorking.getItems().clear();
				        selectedEventList.getItems().clear();
				        dailyNotes.clear();
						mainArea.getChildren().clear();
						String changeNotes = " has successfully created a new daily log for the date of: " + eventDatePicker;
						ChangeRecorderService.logChange(enteredUsername, changeNotes);
						System.out.println(enteredUsername +" daily log submission successful. Returning to main menu...");
						LandingPage.landingPage(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
						
				    }
				    catch (SQLException e)
				    {
				        e.printStackTrace();
		
				        String message = emailSent
				            ? "Hours recorded and email sent, but finalizing the draft failed."
				            : hoursRecorded
				                ? "Hours recorded, but the submission could not be completed."
				                : "Failed to submit Daily Log. Check the database before retrying.";
		
				        new Alert(Alert.AlertType.ERROR, message).showAndWait();
				    }
				    
	    			}
	    			
	    			else
	    			{
	    			    return;
	    			}
		});

		// ---------------- END DAILY LOG SUBMISSION ----------------
		
		
		
		
		
		
		submissionHBox.setAlignment(Pos.CENTER);
		submissionHBox.setPadding(new Insets(20));
		submissionHBox.setSpacing(50);
		
		submissionHBox.getChildren().addAll(saveButton, loadButton, submitButton);
		
		dailyLogMainArea.getChildren().add(headerBar);
		dailyLogMainArea.getChildren().add(datePickerLabel);
		dailyLogMainArea.getChildren().add(eventDatePicker);
		dailyLogMainArea.getChildren().add(personnelPrompt);
		dailyLogMainArea.getChildren().add(personnelBar);
		dailyLogMainArea.getChildren().add(shiftButtonBox);
		dailyLogMainArea.getChildren().add(addDailyEventsHeader);
		dailyLogMainArea.getChildren().add(eventHeaderHBox);
		dailyLogMainArea.getChildren().add(eventHBox);
		dailyLogMainArea.getChildren().add(eventButtons);
		dailyLogMainArea.getChildren().add(textHeader);
		dailyLogMainArea.getChildren().add(new StackPane(dailyNotes));
		dailyLogMainArea.getChildren().add(submissionHBox);
		
		


		
		for (javafx.scene.Node node : dailyLogMainArea.getChildren()) 
		{
			
		    if (node instanceof Button button) 
		    {
		        button.setPrefHeight(50);
		        button.setPrefWidth(300);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 14));
		        button.setTextFill(Color.WHITE);
		        button.setStyle("-fx-background-color: #3b4c75;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #4a6094");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #3b4c75;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #283452;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #4a6094;");});
		        button.setCursor(Cursor.HAND);
	    	}
		    
		}
		
		for (javafx.scene.Node node : shiftButtonBox.getChildren()) 
		{
			
		    if (node instanceof Button button) 
		    {
		        button.setPrefHeight(50);
		        button.setPrefWidth(300);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 14));
		        button.setTextFill(Color.WHITE);
		        button.setStyle("-fx-background-color: #3b4c75;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #4a6094");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #3b4c75;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #283452;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #4a6094;");});
		        button.setCursor(Cursor.HAND);
	    	}
		    
		}
		for (javafx.scene.Node node : eventButtons.getChildren()) 
		{
			
		    if (node instanceof Button button) 
		    {
		        button.setPrefHeight(50);
		        button.setPrefWidth(300);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 14));
		        button.setTextFill(Color.WHITE);
		        button.setStyle("-fx-background-color: #3b4c75;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #4a6094");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #3b4c75;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #283452;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #4a6094;");});
		        button.setCursor(Cursor.HAND);
	    	}
		    
		}
		
		for (javafx.scene.Node node : submissionHBox.getChildren()) 
		{
			
		    if (node instanceof Button button) 
		    {
		        button.setPrefHeight(50);
		        button.setPrefWidth(200);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 14));
		        button.setTextFill(Color.WHITE);
		        button.setStyle("-fx-background-color: #3b4c75;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #4a6094");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #3b4c75;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #283452;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #4a6094;");});
		        button.setCursor(Cursor.HAND);
	    	}
		    
		}
		
		
	    ScrollPane dailyLogScroll = new ScrollPane(dailyLogMainArea);
	    dailyLogScroll.setFitToWidth(true);
	    VBox.setVgrow(dailyLogScroll,Priority.ALWAYS);
	    mainArea.getChildren().add(dailyLogScroll);
		
	}
	

}
