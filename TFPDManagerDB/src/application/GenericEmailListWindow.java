package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.PopulateLists;
import universal.Styling;

public class GenericEmailListWindow 

{
	public static void genericEmailWindow(VBox mainArea, VBox navBar, Group root, Scene scene, int userSecurityLevel, String enteredUsername, String buttonPressed) throws SQLException
	{
			mainArea.getChildren().clear();
			UserOptionsHub.setUpUserOptionVBox(mainArea, navBar, root, scene);
			
			Text editRecipientHeader = new Text();
			editRecipientHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
			editRecipientHeader.setFill(Styling.logoGradient());
			editRecipientHeader.setTextOrigin(VPos.TOP);
			mainArea.getChildren().add(editRecipientHeader);
			if(buttonPressed.equals("GearWashing"))
			{
				editRecipientHeader.setText("Configure Gear Washing Recipients");
			}
			if(buttonPressed.equals("DailyLog"))
			{
				editRecipientHeader.setText("Configure Daily Log Recipients");
			}


			 ObservableList<String> allPersonell =
		                FXCollections.observableArrayList(PopulateLists.allPersonell());
		        

		        ListView<String> allPersonellList =new ListView<>(allPersonell);

		        allPersonellList.setMinSize(300, 150);
		        allPersonellList.setPrefSize(300, 150);
		        allPersonellList.setMaxSize(300, 150);
		        allPersonellList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
		        allPersonellList.setStyle("-fx-selection-bar: #39414d;" +"-fx-selection-bar-non-focused: #22d4b0;" +"-fx-selection-bar-text: white;");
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
		        
		        if ("GearWashing".equals(buttonPressed)) {
		            var recipients = PopulateLists.getGearWashingRecipients();

		            for (int i = 0; i < allPersonellList.getItems().size(); i++) {
		                String username = allPersonellList.getItems().get(i);
		                if (recipients.contains(username)) {
		                    allPersonellList.getSelectionModel().select(i);
		                }
		            }
		        }
		        
		        if ("DailyLog".equals(buttonPressed)) {
		            var recipients = PopulateLists.getDailyLogRecipients();

		            for (int i = 0; i < allPersonellList.getItems().size(); i++) {
		                String username = allPersonellList.getItems().get(i);
		                if (recipients.contains(username)) {
		                    allPersonellList.getSelectionModel().select(i);
		                }
		            }
		        }
			mainArea.getChildren().add(allPersonellList);
			
			Button saveButton = new Button("Save");
			saveButton.setOnAction(event ->
			{
				if("GearWashing".equals(buttonPressed))
				{
				    try 
				    {
				        PopulateLists.saveGearWashingRecipients(
				            List.copyOf(allPersonellList.getSelectionModel().getSelectedItems())
				        );
				        new Alert(Alert.AlertType.INFORMATION, "Recipients saved.").showAndWait();
				    } 
				    catch (SQLException e) {
				        e.printStackTrace();
				        new Alert(Alert.AlertType.ERROR, "Could not save recipients.").showAndWait();
				    }
				}
				if("DailyLog".equals(buttonPressed))
				{
				    try 
				    {
				        PopulateLists.saveDailyLogRecipients(
				            List.copyOf(allPersonellList.getSelectionModel().getSelectedItems())
				        );
				        new Alert(Alert.AlertType.INFORMATION, "Recipients saved.").showAndWait();
				    } 
				    catch (SQLException e) {
				        e.printStackTrace();
				        new Alert(Alert.AlertType.ERROR, "Could not save recipients.").showAndWait();
				    }
				}


			});
			
			Button goBackButton = new Button("Cancel");
			goBackButton.setOnAction(event ->
			{
				EmailUpdaterHub.showEmailUpdaterHub(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
				System.out.println(enteredUsername + " backed out of editing " + buttonPressed + " email configuration menu.");
			});
			
			mainArea.getChildren().add(saveButton);
			mainArea.getChildren().add(goBackButton);
			
			
			VBox.setMargin(saveButton, new Insets(25,0,25,0));
			for (javafx.scene.Node node : mainArea.getChildren()) 
			{
				
			    if (node instanceof Button button) 
			    {
			        button.setPrefHeight(50);
			        button.setPrefWidth(300);
			        button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
			        button.setStyle("-fx-background-color: #0b4b9e;");
			        button.setTextFill(Color.WHITE);
			        button.setMaxWidth(300);
			        button.setMaxHeight(50);
			        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #1d60b8");});
			        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #0b4b9e;");});
			        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #1f6acc;");});
			        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #1d60b8;");});
			        button.setCursor(Cursor.HAND);
		    	}
			    
			}

		}
		
}
