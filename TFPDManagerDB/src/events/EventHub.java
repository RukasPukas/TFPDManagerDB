package events;

import java.sql.SQLException;

import application.UserOptionsHub;
import javafx.geometry.Insets;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.Styling;

public class EventHub 
{
	public static void eventHubInitializer(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene)
	{
		mainArea.getChildren().clear();
		UserOptionsHub.setUpUserOptionVBox(mainArea, navBar, root, scene);

		setUpEventHubGUI(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
		
		
	}
	
	
	private static void setUpEventHubGUI(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene)
	{
		Text headerText = new Text("Select Event Type");
		Styling.logoGradient();
		headerText.setFill(Styling.logoGradient());
		headerText.setFont(Font.font("Menlo",FontWeight.BOLD,20));
		mainArea.getChildren().add(headerText);


		Button fireButton = new Button("Fire Event");
		fireButton.setStyle("-fx-background-color: #c21717;");
		fireButton.setOnMouseEntered(event -> fireButton.setStyle("-fx-background-color: #f20707;"));
		fireButton.setOnMouseExited(event -> fireButton.setStyle("-fx-background-color: #c21717;"));
		fireButton.setTextFill(Color.WHITE);
		fireButton.setOnMouseClicked(event -> 
		{
			try 
			{
				System.out.println(enteredUsername + " pressed add Fire Event Button");
				FireEvent.fireEventInitalizer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
			} 
			catch (SQLException e) 
			{
				System.out.println("Failed to load databases for fire events");
				e.printStackTrace();
			}
			
		});

	    
		Button emsButton = new Button("EMS Event");
		emsButton.setStyle("-fx-background-color: #1a1b40;");
		emsButton.setOnMouseEntered(event -> emsButton.setStyle("-fx-background-color: #232669;"));
		emsButton.setOnMouseExited(event -> emsButton.setStyle("-fx-background-color: #1a1b40;"));
		emsButton.setTextFill(Color.WHITE);
		emsButton.setOnMouseClicked(event -> 
		{
			try 
			{
				EMSEvent.emsEventInitalizer( enteredUsername,  userSecurityLevel,  mainArea,  navBar,  root,  scene);
				System.out.println(enteredUsername + " pressed add EMS Event Button");
			} 
			catch (SQLException e) 
			{
				System.out.println("Failed to load databases for ems events.");
				e.printStackTrace();
			}
			
		});
		
	    
		Button trainingButton = new Button ("Training Event");
		trainingButton.setStyle("-fx-background-color: #9e9c08;");
		trainingButton.setOnMouseEntered(event -> trainingButton.setStyle("-fx-background-color: #c9c608;"));
		trainingButton.setOnMouseExited(event -> trainingButton.setStyle("-fx-background-color: #9e9c08;"));
		trainingButton.setTextFill(Color.WHITE);
		trainingButton.setOnMouseClicked(event -> 
		{
			try 
			{
				System.out.println(enteredUsername + " pressed add Training Event Button");
				TrainingEvent.trainingEventInitalizer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
			} 
			catch (SQLException e) 
			{
				System.out.println("Failed to load database for training events");
				e.printStackTrace();
			}
			
		});
		
		Button gearWashingButton = new Button ("Turnout Gear Wash Record");
		gearWashingButton.setStyle("-fx-background-color: #828782;");
		gearWashingButton.setOnMouseEntered(event -> gearWashingButton.setStyle("-fx-background-color: #949c95;"));
		gearWashingButton.setOnMouseExited(event -> gearWashingButton.setStyle("-fx-background-color: #828782;"));
		gearWashingButton.setTextFill(Color.WHITE);
		gearWashingButton.setOnMouseClicked(event -> 
		{
			try 
			{
				System.out.println(enteredUsername + " pressed add Turnout Gear Washing Event Button");
				TurnoutGearWashRecord.trainingEventInitalizer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
			} 
			catch (SQLException e) 
			{
				System.out.println("Failed to load database for gear wash log,");
				e.printStackTrace();
			}
			
		});
		
		Button PRButton = new Button ("PR Event");
		PRButton.setStyle("-fx-background-color: #ba60e0;");
		PRButton.setOnMouseEntered(event -> PRButton.setStyle("-fx-background-color: #ce73f5;"));
		PRButton.setOnMouseExited(event -> PRButton.setStyle("-fx-background-color: #ba60e0;"));
		PRButton.setTextFill(Color.WHITE);
		PRButton.setOnMouseClicked(event -> 
		{
			try 
			{
				System.out.println(enteredUsername + " pressed add PR Event Button");
				PREvent.prEventInitializer(enteredUsername, userSecurityLevel, mainArea, navBar, root, scene);
			} 
			catch (SQLException e) 
			{
				System.out.println("Failed to load database for PR log,");
				e.printStackTrace();
			}
			
		});

	    
	    
		mainArea.getChildren().addAll(fireButton,emsButton,trainingButton, gearWashingButton, PRButton);

		
		Button[] EventHubButtons = 
			{
				fireButton, emsButton , trainingButton , gearWashingButton, PRButton
	        };

	for (Button button : EventHubButtons) 
	{
		
	    button.setPrefHeight(50);
	    button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
	    button.setMaxWidth(350);
	    button.setMaxHeight(50);
		VBox.setMargin(button, new Insets(30,0,30,0));


	    button.setCursor(Cursor.HAND);
	}
	}

}
