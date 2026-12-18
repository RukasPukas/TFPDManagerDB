package events;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import application.UserOptionsHub;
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
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.ChangeRecorderService;
import universal.PopulateLists;
import universal.Styling;

public class TrainingEvent 
{
	public static void trainingEventInitalizer(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene) throws SQLException
	{
		mainArea.getChildren().clear();
		UserOptionsHub.setUpUserOptionVBox(mainArea, navBar, root, scene);
		
		
		//main VBox
	    VBox trainingInformationArea = new VBox();
	    trainingInformationArea.setSpacing(20);
	    trainingInformationArea.setPadding(new Insets(10));
	    
	    //Fire Event Header Text
		Text trainingHeaderText = new Text("Add Training Event");
		Styling.fireGradient();
		trainingHeaderText.setFill(Styling.trainingGradient());
		trainingHeaderText.setFont(Font.font("Menlo",FontWeight.BOLD,24));
		
		
        Text trainingTypePrompt = new Text("Select Training Type:");
        trainingTypePrompt.setFill(Styling.trainingGradient());
        trainingTypePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));


        
		ObservableList<String> trainingTypes = PopulateLists.mainTrainingTypes();
		ComboBox<String> trainingTypeComboBox = new ComboBox<>(trainingTypes);
		trainingTypeComboBox.getSelectionModel().clearSelection();
		trainingTypeComboBox.setPromptText("Select Training Category:");
		trainingTypeComboBox.setMaxWidth(300);
		trainingTypeComboBox.setCursor(Cursor.HAND);
		trainingTypeComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
		
		
		GridPane trainingInformationSection = new GridPane();

        Text trainingLeadPrompt = new Text("Training Lead:");
        trainingLeadPrompt.setFill(Styling.trainingGradient());
        trainingLeadPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(trainingLeadPrompt, new Insets(0, 15, 50, 0));
        
        
		ObservableList<String> selectableUsers = PopulateLists.allPersonell(); 
		ComboBox<String> trainingLeadComboBox = new ComboBox<>(selectableUsers);
		trainingLeadComboBox.getSelectionModel().clearSelection();
		trainingLeadComboBox.setPromptText("Select Training Lead:");
		trainingLeadComboBox.setMaxWidth(300);
		trainingLeadComboBox.setCursor(Cursor.HAND);
        GridPane.setMargin(trainingLeadComboBox, new Insets(0, 15, 0, 10));
        trainingLeadComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        
        Text helperPrompt = new Text("(Select most senior member if not applicable)");
        helperPrompt.setFill(Styling.trainingGradient());
        helperPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,12));
        GridPane.setMargin(helperPrompt, new Insets(0, 15, 0, 10));
        
        Text additionalMembers = new Text("Additional Members:");
        additionalMembers.setFill(Styling.trainingGradient());
        additionalMembers.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(additionalMembers, new Insets(0, 15, 50, 0));
        
        ListView<String> allPersonellList =new ListView<>(selectableUsers);

        allPersonellList.setMinSize(300, 150);
        allPersonellList.setPrefSize(300, 150);
        allPersonellList.setMaxSize(300, 150);
        allPersonellList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        allPersonellList.setStyle(
                "-fx-selection-bar: #39414d;" +
                "-fx-selection-bar-non-focused: #a4ad1d;" +
                "-fx-selection-bar-text: white;"
        );
        GridPane.setMargin(allPersonellList, new Insets(75, 30, 0, 25));
        allPersonellList.setCellFactory(listView -> //for selection of multiple list cells members
        {
            ListCell<String> cell = new ListCell<>()
            {
                protected void updateItem(String item, boolean empty)
                {
                    super.updateItem(item, empty);

                    if (empty || item == null)
                    {
                        setText(null);
                    }
                    else
                    {
                        setText(item);
                    }
                }
            };

            cell.addEventFilter(MouseEvent.MOUSE_PRESSED, event ->
            {
                if (!cell.isEmpty())
                {
                    int index = cell.getIndex();

                    if (allPersonellList.getSelectionModel().isSelected(index))
                    {
                    	allPersonellList.getSelectionModel().clearSelection(index);
                    }
                    else
                    {
                    	allPersonellList.getSelectionModel().select(index);
                    }

                    event.consume();
                }
            });

            return cell;
        });
        
        Text durationPrompt = new Text("Duration in Hours:");
        durationPrompt.setFill(Styling.trainingGradient());
        durationPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(durationPrompt, new Insets(0, 0, 0, 50));
        
        ObservableList<String> durationList = FXCollections.observableArrayList(".5","1","1.5","2","2.5","3","3.5","4","4.5","5","5.5","6","6.5","7","7.5","8","8.5","9","9.5","10");
		ComboBox<String> durationComboBox = new ComboBox<>(durationList);
		durationComboBox.getSelectionModel().clearSelection();
		durationComboBox.setPromptText("Duration:");
		durationComboBox.setMaxWidth(160);
		durationComboBox.setCursor(Cursor.HAND);
		durationComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
		GridPane.setMargin(durationComboBox, new Insets(100, 0, 0, 50));
		
        Text datePickerLabel = new Text("Select Date of Training:");
        datePickerLabel.setFill(Styling.trainingGradient());
        datePickerLabel.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(datePickerLabel, new Insets(0, 15, 75, 0));
        
        DatePicker eventDatePicker = new DatePicker();
        eventDatePicker.getEditor().setFont(Font.font("Menlo", FontWeight.BOLD, 14));
		
        
        //column -> Row
        trainingInformationSection.add(trainingLeadPrompt, 0, 0);
        trainingInformationSection.add(trainingLeadComboBox, 1, 0);
        trainingInformationSection.add(helperPrompt, 2, 0);
        trainingInformationSection.add(additionalMembers, 0, 1);
        trainingInformationSection.add(allPersonellList, 1, 1);
        trainingInformationSection.add(durationPrompt, 2, 1);
        trainingInformationSection.add(durationComboBox, 2, 1);
        trainingInformationSection.add(datePickerLabel, 0, 3);
        trainingInformationSection.add(eventDatePicker, 1, 3);
		
		
		//Training Submission area
 		VBox trainingSubmitBox = new VBox();
 		trainingSubmitBox.setAlignment(Pos.CENTER);
 		
 		Button trainingSubmitButton = new Button("Submit");
 		trainingSubmitBox.setMargin(trainingSubmitButton, new Insets(0, 0, 20, 0));
 		trainingSubmitButton.setOnMouseClicked(event -> 
 		{
		//----------------------------------------------------------------------------SUBMISSION SECTION---------------------------------------------------------------------
			//date picker authentication---------------------------------------------------------
		    if (eventDatePicker.getValue() == null)
		    {
		        new Alert(Alert.AlertType.ERROR, "Select an event date.").showAndWait();
		        return;
		    }
		    LocalDate selectedDate = eventDatePicker.getValue();
		    String eventDate = selectedDate.toString();
		   
		  //End date picker authentication-------------------------------------------------------------
		  //Training type authentication---------------------------------------------------------------
	    	String trainingTypeComboBoxSelection = trainingTypeComboBox.getSelectionModel().getSelectedItem();
	    	if (trainingTypeComboBoxSelection == null)
	    	{
	    	    new Alert(Alert.AlertType.ERROR, "Select a training type option.").showAndWait();
	    	    return;
	    	}
		  //End Training type authentication-----------------------------------------------------------
	      //Training duration authentication-----------------------------------------------------------
	    	String trainingDurationSelected = durationComboBox.getSelectionModel().getSelectedItem();
	    	if (trainingDurationSelected == null || trainingDurationSelected.isBlank()) {
	    	    new Alert(Alert.AlertType.ERROR, "Select a training duration.").showAndWait();
	    	    return;
	    	}
	    	float trainingDuration = Float.parseFloat(trainingDurationSelected.trim());
	    //End training duration authentication---------------------------------------------------------
	    	
	    	// training lead authentication------------------------------------------------------------
	    	String trainingLead = trainingLeadComboBox.getSelectionModel().getSelectedItem();
	    	if (trainingLead == null || trainingLead.isBlank()) {
	    	    new Alert(Alert.AlertType.ERROR, "Select a training lead.").showAndWait();
	    	    return;
	    	}
	    	//end training lead authentication--------------------------------------------------------
	    	//Additional training members-------------------------------------------------------------
	    	String additionalPersonnelToReturn;
	    	List<String> selectedAdditionalPersonnel = new ArrayList<>(allPersonellList.getSelectionModel().getSelectedItems());
	    	if (selectedAdditionalPersonnel.isEmpty())
	    	{
	    	    new Alert(Alert.AlertType.ERROR, "Select other persons involved in the training.").showAndWait();
	    	    return;
	    	}
	    	else
	    	{
	    		 additionalPersonnelToReturn = String.join(", ", selectedAdditionalPersonnel);
	    	}
	    	//End additional training members authentication------------------------------------------
	    	
	    	//-----------------------------------------------------------console display test-------------------------------
	    	System.out.println();
	    	System.out.println("----------------------------------Training Printout-------------------");
	    	System.out.println("Date Of Training: " + eventDate);
	    	System.out.println("Training Type: " + trainingTypeComboBoxSelection);
	    	System.out.println("Training duration: " + trainingDuration);
	    	System.out.println("Training Lead: " + trainingLead);
	    	System.out.println("Additional Personnel: " + additionalPersonnelToReturn);
	    	//-----------------------------------------------------------console display test end---------------------------
	    	
	         TrainingCall call = new TrainingCall(eventDate, trainingTypeComboBoxSelection, trainingDuration, trainingLead, additionalPersonnelToReturn);
	        
	         try
	         {
	        	 
				TrainingRepository.saveTrainingEvent(call);
				new Alert(Alert.AlertType.INFORMATION, "Training event saved.").showAndWait();
				String changesMade = enteredUsername + " created a new training event for the date of: " + eventDate + " with the training type of: " + trainingTypeComboBoxSelection;
				ChangeRecorderService.logChange(enteredUsername, changesMade);
				EventHub.eventHubInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
			}
	         catch (SQLException e) {
				
	        	 new Alert(Alert.AlertType.ERROR, "Failed to save the training event.").showAndWait();
	        	 System.out.println("Save of training event failed.");
	        	 e.printStackTrace();
			}
		//----------------------------------------------------------------------------SUBMISSION SECTION---------------------------------------------------------------------
 		});
 		Button goBackButton = new Button("Go Back");
 		trainingSubmitBox.setMargin(goBackButton, new Insets(20, 0, 20, 0));
 		goBackButton.setOnMouseClicked(event -> 
		{
			 
			
				System.out.println(enteredUsername + " backed out of add training Event.");
				EventHub.eventHubInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
		});
 		
 		
 		
 		trainingSubmitBox.getChildren().add(trainingSubmitButton);
 		trainingSubmitBox.getChildren().add(goBackButton);
        

        
        
		
		
		
		trainingInformationArea.getChildren().add(trainingHeaderText);
		trainingInformationArea.getChildren().add(trainingTypePrompt);
		trainingInformationArea.getChildren().add(trainingTypeComboBox);
		trainingInformationArea.getChildren().add(trainingInformationSection);
		trainingInformationArea.getChildren().add(trainingSubmitBox);
		
		for (javafx.scene.Node node : trainingSubmitBox.getChildren()) 
		{
			
		    if (node instanceof Button button) 
		    {
		        button.setPrefHeight(50);
		        button.setPrefWidth(300);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
		        button.setStyle("-fx-background-color: #ebeced;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #e3dc05");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #ebeced;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #aba622;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #e3dc05;");});
		        button.setCursor(Cursor.HAND);
	    	}
		    
		}
		

		
	    ScrollPane trainingInformationScroll = new ScrollPane(trainingInformationArea);
	    trainingInformationScroll.setFitToWidth(true);

	    VBox.setVgrow(trainingInformationScroll,Priority.ALWAYS);
	    
	    mainArea.getChildren().add(trainingInformationScroll);
		
	}
	
	
}
