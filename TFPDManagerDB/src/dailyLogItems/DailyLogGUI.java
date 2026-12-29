package dailyLogItems;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import application.EventListRepository;
import application.UserOptionsHub;
import application.EventListRepository.EventListItem;
import events.EventHub;
import events.PRCall;
import events.PRRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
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
