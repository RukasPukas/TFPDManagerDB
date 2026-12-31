package events;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import application.UserOptionsHub;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.ChangeRecorderService;
import universal.PopulateLists;
import universal.Styling;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.Priority;

public class EMSEvent 
{
	public static void emsEventInitalizer(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene) throws SQLException
	{
		mainArea.getChildren().clear();
		UserOptionsHub.setUpUserOptionVBox(mainArea, navBar, root, scene);
		
		
		
		//main VBox
	    VBox callInformationArea = new VBox();
	    callInformationArea.setSpacing(20);
	    callInformationArea.setPadding(new Insets(10));
	    
	    //EMS Event Header Text
		Text emsHeaderText = new Text("Add EMS Event");
		Styling.logoGradient();
		emsHeaderText.setFill(Styling.logoGradient());
		emsHeaderText.setFont(Font.font("Menlo",FontWeight.BOLD,24));
	
		//Dispatch Information VBox Section
		GridPane dispatchSection = new GridPane();
		//------------------------------------------------------row 1 -----------------------------------------

        Text runNumberLabel = new Text("Run Number:");
        runNumberLabel.setFill(Styling.logoGradient());
        runNumberLabel.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(runNumberLabel, new Insets(0, 15, 50, 0));
        
        
        String getYear = String.valueOf(LocalDate.now().getYear());
        TextField runYearTF = new TextField(getYear);
        runYearTF.setPromptText("Year");
        runYearTF.setPrefWidth(50);
        runYearTF.setFont(Font.font("Menlo",FontWeight.BOLD,14));
        GridPane.setMargin(runYearTF, new Insets(0, 25, 0, 0));
        runYearTF.setTextFormatter(new TextFormatter<String>(change ->
        {
            if (change.getControlNewText().matches("[0-9]*"))
            {
                return change;
            }

            return null;
        }));
        


        TextField runNumberTF = new TextField();
        runNumberTF.setPromptText("Run Number");
        GridPane.setMargin(runNumberTF, new Insets(0, 10, 0, 0));
        runNumberTF.setFont(Font.font("Menlo",FontWeight.BOLD,14));
        runNumberTF.setTextFormatter(new TextFormatter<String>(change ->
        {
            if (change.getControlNewText().matches("[0-9]*"))
            {
                return change;
            }

            return null;
        }));

       
        
        Text noLeadingPrompt = new Text("(No leading 0s, only the run number itself.)");
        noLeadingPrompt.setFill(Styling.logoGradient());
        noLeadingPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,12));
        GridPane.setMargin(noLeadingPrompt, new Insets(0,10,0,0));
        
        
        

        

        
        // column -> Row
        dispatchSection.add(runNumberLabel, 0, 0);
        dispatchSection.add(runYearTF, 1, 0);
        dispatchSection.add(runNumberTF, 2, 0);
        dispatchSection.add(noLeadingPrompt, 3, 0);


        
        Platform.runLater(() -> runNumberTF.requestFocus());
        
        

        //-----------------------------------------------end row 1 -----------------------------------------------------
        
        //-----------------------------------------------Row 2----------------------------------------------------------
        Text datePickerLabel = new Text("Select Date of Run:");
        datePickerLabel.setFill(Styling.logoGradient());
        datePickerLabel.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(datePickerLabel, new Insets(0, 0, 50, 0));
        
        DatePicker eventDatePicker = new DatePicker();
        eventDatePicker.getEditor().setFont(Font.font("Menlo", FontWeight.BOLD, 14));
        

		// column -> Row
        dispatchSection.add(datePickerLabel, 0, 1);
        dispatchSection.add(eventDatePicker, 1, 1);

        
        //-------------------------------------------end Row 2-----------------------------------------------------------
        
        //-------------------------------------------Row 3--------------------------------------------------------------
        Text timeCallLabel = new Text("Time Call Was Generated:");
        timeCallLabel.setFill(Styling.logoGradient());
        timeCallLabel.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(timeCallLabel, new Insets(0, 15, 50, 0));
        
        TextField hourTF = new TextField();
        hourTF.setPromptText("Time  in 24 hour format");
        hourTF.setPrefWidth(50);
        hourTF.setFont(Font.font("Menlo",FontWeight.BOLD,14));
        GridPane.setMargin(hourTF, new Insets(0, 25, 0, 0));
        hourTF.setTextFormatter(new TextFormatter<String>(change ->
        {
            String newText = change.getControlNewText();
            
            if (change.getControlNewText().matches("[0-9]*") && newText.length() <= 4)
            {
                return change;
            }

            return null;
        }));
        
        Text hourExamplePrompt = new Text("(Example: 0630)");
        hourExamplePrompt.setFill(Styling.logoGradient());
        hourExamplePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,12));
        GridPane.setMargin(hourExamplePrompt, new Insets(0,25,0,0));
        
        
        
        dispatchSection.add(timeCallLabel, 0, 2);
        dispatchSection.add(hourTF, 1, 2);
        dispatchSection.add(hourExamplePrompt, 2, 2);
        
        
        Text uitilzedAssets = new Text("Utilized Apparatus:");
        uitilzedAssets.setFill(Styling.logoGradient());
        uitilzedAssets.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(uitilzedAssets, new Insets(0, 15, 50, 0));
        
        
        ObservableList<String> allApparati =
                FXCollections.observableArrayList(PopulateLists.departmentVehicles());
        

        ListView<String> allApparatiList =new ListView<>(allApparati);

        allApparatiList.setMinSize(300, 150);
        allApparatiList.setPrefSize(300, 150);
        allApparatiList.setMaxSize(300, 150);
        allApparatiList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        allApparatiList.setStyle(
                "-fx-selection-bar: #39414d;" +
                "-fx-selection-bar-non-focused: #22d4b0;" +
                "-fx-selection-bar-text: white;"
        );
        GridPane.setMargin(allApparatiList, new Insets(75, 30, 0, 25));
        allApparatiList.setCellFactory(listView -> //for selection of multiple list cells members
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

                    if (allApparatiList.getSelectionModel().isSelected(index))
                    {
                    	allApparatiList.getSelectionModel().clearSelection(index);
                    }
                    else
                    {
                    	allApparatiList.getSelectionModel().select(index);
                    }

                    event.consume();
                }
            });

            return cell;
        });
        
        
        
        
        
        dispatchSection.add(uitilzedAssets, 0, 3);
        dispatchSection.add(allApparatiList, 1, 3);
        
        
        //begin call lead section
		GridPane EMSCallLeadSectionGP = new GridPane();
		
        Text emsCallLeadPrompt = new Text("Call Lead:");
        emsCallLeadPrompt.setFill(Styling.logoGradient());
        emsCallLeadPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(emsCallLeadPrompt, new Insets(0, 15, 50, 0));
        
		ObservableList<String> selectableUsers = PopulateLists.emsUsers();
		ComboBox<String> userComboBox = new ComboBox<>(selectableUsers);
		userComboBox.getSelectionModel().clearSelection();
		userComboBox.setPromptText("Select Call Lead:");
		userComboBox.setMaxWidth(300);
		userComboBox.setCursor(Cursor.HAND);
        GridPane.setMargin(userComboBox, new Insets(0, 15, 0, 10));
        userComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        
        Text additionalEMSPrompt = new Text("Additional Members:");
        additionalEMSPrompt.setFill(Styling.logoGradient());
        additionalEMSPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(additionalEMSPrompt, new Insets(0, 15, 50, 25));
        
        
        ObservableList<String> allPersonell =
                FXCollections.observableArrayList(PopulateLists.allPersonell());
        

        ListView<String> allPersonellList =new ListView<>(allPersonell);

        allPersonellList.setMinSize(300, 150);
        allPersonellList.setPrefSize(300, 150);
        allPersonellList.setMaxSize(300, 150);
        allPersonellList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        allPersonellList.setStyle(
                "-fx-selection-bar: #39414d;" +
                "-fx-selection-bar-non-focused: #22d4b0;" +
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
//----------------------------------------------------------working here-----------------------------------------------------------------------------    
        Text mutualAidPrompt = new Text("Mutual Aid:");
        mutualAidPrompt.setFill(Styling.logoGradient());
        mutualAidPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(mutualAidPrompt, new Insets(0, 15, 25, 0));

		
	        ObservableList<String> MACBoxList =FXCollections.observableArrayList("None", "Given","Received");
	        ComboBox<String> MACBox =new ComboBox<>(MACBoxList);
			MACBox.getSelectionModel().select(0);;
			MACBox.setMaxWidth(300);
			MACBox.setCursor(Cursor.HAND);
	        GridPane.setMargin(MACBox, new Insets(0, 15, 0, 10));
	        MACBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");


	        
	    	ObservableList<String> selectableEMSMA = PopulateLists.populateEMSMAService();
	        ListView<String> allEMSMAList =new ListView<>(selectableEMSMA);
	        allEMSMAList.setMinSize(300, 150);
	        allEMSMAList.setPrefSize(300, 150);
	        allEMSMAList.setMaxSize(300, 150);
	        allEMSMAList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
	        allEMSMAList.setStyle(
	                "-fx-selection-bar: #39414d;" +
	                "-fx-selection-bar-non-focused: #4b64bd;" +
	                "-fx-selection-bar-text: white;"
	        );
	        GridPane.setMargin(allEMSMAList, new Insets(75, 30, 0, 25));
	        allEMSMAList.setCellFactory(listView -> //for selection of multiple list cells members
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

	                    if (allEMSMAList.getSelectionModel().isSelected(index))
	                    {
	                    	allEMSMAList.getSelectionModel().clearSelection(index);
	                    }
	                    else
	                    {
	                    	allEMSMAList.getSelectionModel().select(index);
	                    }

	                    event.consume();
	                }
	            });
	           
	            
	            return cell;
	        });
	        allEMSMAList.disableProperty().bind(MACBox.getSelectionModel().selectedIndexProperty().isEqualTo(0));
	        

		//-------------------------------------------------------------------------------------------------------------------------------
        Text pdRequestPrompt = new Text("Requested by PD:");
        pdRequestPrompt.setFill(Styling.logoGradient());
        pdRequestPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(pdRequestPrompt, new Insets(0, 15, 15, 0));
        
		CheckBox pdCB = new CheckBox("Requested by PD?");
		pdCB.setSelected(false);
		
		
    	ObservableList<String> selectablePDs = PopulateLists.policeDepartmentsService();
		ComboBox<String> pdComboBox = new ComboBox<>(selectablePDs);
		pdComboBox.getSelectionModel().clearSelection();
		pdComboBox.setPromptText("Department:");
		pdComboBox.setMaxWidth(300);
		pdComboBox.setCursor(Cursor.HAND);
        GridPane.setMargin(pdComboBox, new Insets(15, 0, 0, 0));
        pdComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        pdComboBox.disableProperty().bind(pdCB.selectedProperty().not());
        
        
        //column -> Row
        EMSCallLeadSectionGP.add(emsCallLeadPrompt, 0, 0);
        EMSCallLeadSectionGP.add(userComboBox, 1, 0);
        EMSCallLeadSectionGP.add(additionalEMSPrompt, 2, 0);
        EMSCallLeadSectionGP.add(allPersonellList, 3, 0);
        EMSCallLeadSectionGP.add(mutualAidPrompt, 0, 1);
        EMSCallLeadSectionGP.add(MACBox, 1, 1);
        EMSCallLeadSectionGP.add(allEMSMAList, 1, 2);
        EMSCallLeadSectionGP.add(pdCB, 3, 3);
        EMSCallLeadSectionGP.add(pdComboBox, 3, 4);
        
        //disposition Section
		GridPane EMSDispositionGP = new GridPane();
		
        Text dispositionPrompt = new Text("Disposition:");
        dispositionPrompt.setFill(Styling.logoGradient());
        dispositionPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(dispositionPrompt, new Insets(0, 15, 50, 0));
     

    	ObservableList<String> selectableDispositions = PopulateLists.selectDispositionsService();
		ComboBox<String> dispositionComboBox = new ComboBox<>(selectableDispositions);
		dispositionComboBox.getSelectionModel().clearSelection();
		dispositionComboBox.setPromptText("Disposition:");
		dispositionComboBox.setPrefWidth(225);
		dispositionComboBox.setCursor(Cursor.HAND);
        GridPane.setMargin(dispositionComboBox, new Insets(0, 0, 0, 0));
        dispositionComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");


    	
        Text destinationPrompt = new Text("Destination:");
        destinationPrompt.setFill(Styling.logoGradient());
        destinationPrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(destinationPrompt, new Insets(0, 15, 50, 25));
        

    	ObservableList<String> selectableDestinations = PopulateLists.selectableDestinationsService();
		ComboBox<String> destinationComboBox = new ComboBox<>(selectableDestinations);
		destinationComboBox.getSelectionModel().clearSelection();
		destinationComboBox.setPromptText("Destination:");
		destinationComboBox.setPrefWidth(300);
		destinationComboBox.setCursor(Cursor.HAND);
        GridPane.setMargin(destinationComboBox, new Insets(0, 0, 0, 150));
        destinationComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        destinationComboBox.disableProperty().bind(dispositionComboBox.valueProperty().isNotEqualTo("Treat/Transport"));
        
        Text callTypePrompt = new Text("Call Type:");
        callTypePrompt.setFill(Styling.logoGradient());
        callTypePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(callTypePrompt, new Insets(0, 15, 50, 0));
        
        ObservableList<String> selectableCallTypes = PopulateLists.populateEMSCallTypes();
        ComboBox<String> callTypeComboBox = new ComboBox<>(selectableCallTypes);
        callTypeComboBox.setPromptText("Call Type:");
        callTypeComboBox.setPrefWidth(225);
        callTypeComboBox.setCursor(Cursor.HAND);
        callTypeComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        
    	//FD Assistance 
        Text fdAssistancePrompt = new Text("Fire Assistance Requested?:");
        fdAssistancePrompt.setFill(Styling.logoGradient());
        fdAssistancePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        GridPane.setMargin(fdAssistancePrompt, new Insets(0, 0, 50, 25));
    	CheckBox fireAssistanceCB = new CheckBox();
    	GridPane.setMargin(fireAssistanceCB, new Insets(0, 0, 50, 275));
    	fireAssistanceCB.setSelected(false);
        
        EMSDispositionGP.add(dispositionPrompt, 0, 0);
        EMSDispositionGP.add(dispositionComboBox, 1, 0);
        EMSDispositionGP.add(destinationPrompt, 2, 0);
        EMSDispositionGP.add(destinationComboBox, 2, 0);
        EMSDispositionGP.add(callTypePrompt, 0, 1);
        EMSDispositionGP.add(callTypeComboBox, 1, 1);
        EMSDispositionGP.add(fdAssistancePrompt, 2, 1);
        EMSDispositionGP.add(fireAssistanceCB, 2, 1);
        
		//Submit button VBox Area
		VBox emsSubmitVBox = new VBox();
		emsSubmitVBox.setAlignment(Pos.CENTER);
		
//--------------------------------------------------------------------------------SUBMISSION SECTION---------------------------------------------------------------------------		
		Button emsSubmitButton = new Button("Submit"); 
		emsSubmitVBox.setMargin(emsSubmitButton, new Insets(0, 0, 20, 0));
		
		emsSubmitButton.setOnMouseClicked(event ->
		{
			
			//Run Number year authentication-----------------------------------------------------
			String runYearText = runYearTF.getText().trim();
			if(!runYearText.matches("[0-9]{4}"))
			{
				 new Alert(Alert.AlertType.ERROR,"Enter a four-digit year, like 2025.").showAndWait();
		        return;
			}
			//end Run Number year authentication-------------------------------------------------
			//Run Number authentication ---------------------------------------------------------
			String runNumberText = runNumberTF.getText().trim();
			if(!runNumberText.matches("[0-9]{4}"))
			{
				 new Alert(Alert.AlertType.ERROR,"Enter a four-digit run number, like 1510.").showAndWait();
		        return;
			}
			//End Run Number authentication
			
			//date picker authentication---------------------------------------------------------
		    if (eventDatePicker.getValue() == null)
		    {
		        new Alert(Alert.AlertType.ERROR, "Select an event date.").showAndWait();
		        return;
		    }
		    LocalDate selectedDate = eventDatePicker.getValue();
		    String eventDate = selectedDate.toString();
		   
		  //End date picker authentication-------------------------------------------------------------
		    //CallTime authentication------------------------------------------------------------------
		    String timeText = hourTF.getText().trim();

		    if (!timeText.matches("[0-9]{4}")) 
		    {
		        new Alert(Alert.AlertType.ERROR,"Enter a four-digit time, like 0835.").showAndWait();
		        return;
		    }
		    int callTime = Integer.parseInt(timeText);

		    if (callTime / 100 > 23 || callTime % 100 > 59) 
		    {
		        new Alert(Alert.AlertType.ERROR, "Enter a valid 24-hour time, like 0835 or 2359.").showAndWait();
		        return;
		    }
		    //end call time authentication ----------------------------------------------------------
		    //Utilized Apparatus Authentication -----------------------------------------------------
		    List<String> selectedApparatus = new ArrayList<>(allApparatiList.getSelectionModel().getSelectedItems());
		    	if (selectedApparatus.isEmpty())
		    	{
		    	    new Alert(Alert.AlertType.ERROR, "Select at least one apparatus.").showAndWait();
		    	    return;
		    	}
		    	String selectedApparatusToReturn = String.join(", ", selectedApparatus);
		    //End Utilized Apparatus Authentication--------------------------------------------------
		    //Call lead selection Authentication-----------------------------------------------------
		    	String selectedCallLead = userComboBox.getSelectionModel().getSelectedItem();
		    	if(selectedCallLead == null || selectedCallLead.isEmpty())
		    	{
		    	    new Alert(Alert.AlertType.ERROR, "Select at least one call lead.").showAndWait();
		    	    return;
		    	}
		    //End Call lead Authentication-----------------------------------------------------------
		    //Additional Crew Authentication---------------------------------------------------------
		    	String additionalPersonnelToReturn;
		    	List<String> selectedAdditionalPersonnel = new ArrayList<>(allPersonellList.getSelectionModel().getSelectedItems());
		    	if (selectedAdditionalPersonnel.isEmpty())
		    	{
		    		additionalPersonnelToReturn = "None";
		    	}
		    	else
		    	{
		    		 additionalPersonnelToReturn = String.join(", ", selectedAdditionalPersonnel);
		    	}
	    	//End additional Crew Authentication-----------------------------------------------------
		    //Mutual Aid Authentication Section -----------------------------------------------------
		    	String mutualAidComboBoxSelection = MACBox.getSelectionModel().getSelectedItem();
		    	if (mutualAidComboBoxSelection == null)
		    	{
		    	    new Alert(Alert.AlertType.ERROR, "Select a mutual aid option.").showAndWait();
		    	    return;
		    	}
		    	String mutualAidDepartmentToReturn;
		    	if ("None".equals(mutualAidComboBoxSelection)) 
		    	{
		    	    mutualAidDepartmentToReturn = "None";
		    	} 
		    	else
		    	{
		    	    List<String> mutualAidDepartmentsSelected = allEMSMAList.getSelectionModel().getSelectedItems();
		    	    if (mutualAidDepartmentsSelected.isEmpty()) 
		    	    {
		    	        new Alert(Alert.AlertType.ERROR,"Select at least one mutual aid department if mutual aid was given or received.").showAndWait();
		    	        return;
		    	    }

		    	    mutualAidDepartmentToReturn = String.join(", ", mutualAidDepartmentsSelected);
		    	}
		    	

		    	
	    	//End Mutual Aid Authentication Section --------------------------------------------------
	    	//PD Authentication Section --------------------------------------------------------------
		    	String pdRequestR;
		    	String pdRequested;
		    	if(!pdCB.isSelected())
		    	{
		    		pdRequested ="No";
		    		pdRequestR = "None";
		    	}
		    	else
		    	{
		    		pdRequested ="Yes";
		    		pdRequestR = pdComboBox.getSelectionModel().getSelectedItem();
		    		if(pdRequestR == null)
		    		{
		    	        new Alert(Alert.AlertType.ERROR,"Select at least one police department.").showAndWait();
		    	        return;
		    		}
		    		
		    	}
	    	//END PD Authentication Section-----------------------------------------------------------
	    	//Disposition/Destination Authentication Section------------------------------------------
		    	String dispositionSelection = dispositionComboBox.getSelectionModel().getSelectedItem();
		    	String destinationSelection;
		    	if(dispositionSelection == null)
		    	{
	    	        new Alert(Alert.AlertType.ERROR,"Select a disposition type.").showAndWait();
	    	        return;
		    	}
		    	else
		    	{
		    		if(!dispositionSelection.equals("Treat/Transport"))
		    		{
		    			destinationSelection = "None";
		    		}
		    		else
		    		{
		    			destinationSelection = destinationComboBox.getSelectionModel().getSelectedItem();
		    			if(destinationSelection == null || destinationSelection.isBlank())
		    			{
			    	        new Alert(Alert.AlertType.ERROR,"Select a destination.").showAndWait();
			    	        return;
		    			}
		    		}
		    	}
		    	//Get Fire Assistance Request---------------------------------------------------------
		    	
		    	String fireAssistanceRequested = "NO";
		    	if(fireAssistanceCB.isSelected())
		    	{
		    		fireAssistanceRequested = "YES";
		    	}
		    	
		    	
		    	
		    	
		    	//end fire assistance request --------------------------------------------------------
		    	//Get call type section---------------------------------------------------------------
		    	String callTypeSelection = callTypeComboBox.getSelectionModel().getSelectedItem();
		    	String roscSelection = "NO";
		    	if(callTypeSelection == null)
		    	{
	    	        new Alert(Alert.AlertType.ERROR,"Select a call type.").showAndWait();
	    	        return;
		    	}
		    	if(callTypeSelection.equals("Cardiac Arrest"))
		    	{
		    		Alert roscAlert = new Alert(Alert.AlertType.CONFIRMATION,"Was there ROSC?", ButtonType.YES, ButtonType.NO);

		    			roscAlert.setTitle("ROSC Confirmation");
		    			roscAlert.setHeaderText(null);

		    			ButtonType response = roscAlert.showAndWait().orElse(null);

		    			if (response == null)
		    			{
		    			    return;
		    			}
		    			else if (response == ButtonType.YES)
		    			{
		    			    roscSelection = "YES";
		    			}
		    			else
		    			{
		    			    roscSelection = "NO";
		    			}
		    	}
		    	
		    	
		    
		    //End Disposition/Destination Authentication Section -------------------------------------
		    	
	    	//START GATHERING INFORMATION--------------------------------------------------------------------------------------------------
		    	
		    	//-----------------------------console display---------------------------------------------------
		    	System.out.println();
		    	System.out.println("-------------------------------------EMS Information Report----------------------------------------");
		    	System.out.println("Event Date: " + eventDate);
		    	System.out.println("Complete Run Number: " + runYearText + "-" + runNumberText);
		    	System.out.println("Time Of Call: " + callTime);
		    	System.out.println("Apparatus Used: " + selectedApparatusToReturn);
		    	System.out.println("Call Lead: " + selectedCallLead);
		    	System.out.println("Additoinal Personnel: " + additionalPersonnelToReturn);
		    	System.out.println("Mutual Aid Used: " + mutualAidComboBoxSelection);
		    	System.out.println("Mutual Aid Departments Utilized: " + mutualAidDepartmentToReturn);
		    	System.out.println("PD Requested: " + pdRequested);
		    	System.out.println("PD Department Making Request: " + pdRequestR);
		    	System.out.println("Disposition Type: " + dispositionSelection);
		    	System.out.println("Destination: " + destinationSelection);
		    	System.out.println("Call Type: " + callTypeSelection);
		    	System.out.println("ROSC: " + roscSelection);
		    	System.out.println("Fire Assistance Requested: " + fireAssistanceRequested);
		    	//-----------------------------end console display-----------------------------------------------
		    	
		    	EMSCall call = new EMSCall(eventDate, runYearText, runNumberText, callTime, selectedApparatusToReturn,selectedCallLead,
		    			additionalPersonnelToReturn, mutualAidComboBoxSelection, mutualAidDepartmentToReturn, pdRequested, pdRequestR,
		    			dispositionSelection, destinationSelection, callTypeSelection, roscSelection, fireAssistanceRequested);
		    		
		    	
	    	//END START GATHERING INFORMATION--------------------------------------------------------------------------------------------------
		    	
		    // save information from form here------------------------------
		    	try 
		    	{
		    	    long eventId = EMSCallRepository.saveEMSCall(call);
		    	    new Alert(Alert.AlertType.INFORMATION, "EMS run saved. Event ID: " + eventId).showAndWait();
					System.out.println(enteredUsername + " submitted a EMS Event form.");
					String eventInformation = new String(enteredUsername + " created a new EMS event for the following runs:\n" + runYearText + "-" + runNumberText);
					ChangeRecorderService.logChange(enteredUsername, eventInformation);
					EventHub.eventHubInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
		    	    
		    	}
		    	catch (SQLException e)
		    	{
		    	    e.printStackTrace();
		    	    new Alert(Alert.AlertType.ERROR, "Could not save the EMS run.").showAndWait();
		    	}
		    	
		});
		
//--------------------------------------------------------------------------------SUBMISSION SECTION---------------------------------------------------------------------------	
//----------------------------------------------------------------------------------------END----------------------------------------------------------------------------------
		Button goBackButton = new Button("Go Back");
		emsSubmitVBox.setMargin(goBackButton, new Insets(20, 0, 20, 0));

 		goBackButton.setOnMouseClicked(event -> 
		{
			 
			
				System.out.println(enteredUsername + " backed out of add EMS Event.");
				EventHub.eventHubInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
		});
 		
		emsSubmitVBox.getChildren().add(emsSubmitButton);
		emsSubmitVBox.getChildren().add(goBackButton);
		
		//add everything to main VBox Here
		callInformationArea.getChildren().add(emsHeaderText);
		callInformationArea.getChildren().add(dispatchSection);
		callInformationArea.getChildren().add(EMSCallLeadSectionGP);
		callInformationArea.getChildren().add(EMSDispositionGP);
		callInformationArea.getChildren().add(emsSubmitVBox);
		
		
		for (javafx.scene.Node node : emsSubmitVBox.getChildren()) 
		{
			
		    if (node instanceof Button button) 
		    {
		        button.setPrefHeight(50);
		        button.setPrefWidth(300);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
		        button.setStyle("-fx-background-color: #ebeced;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #4699f2");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #ebeced;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #316dad;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #4699f2;");});
		        button.setCursor(Cursor.HAND);
	    	}
		    
		}
		
	    ScrollPane callInformationScroll = new ScrollPane(callInformationArea);
	    callInformationScroll.setFitToWidth(true);

	    VBox.setVgrow(callInformationScroll,Priority.ALWAYS);
	    
	    mainArea.getChildren().add(callInformationScroll);
		
		

	}
	

	
}
