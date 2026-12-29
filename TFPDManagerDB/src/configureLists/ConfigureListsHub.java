package configureLists;

import java.sql.SQLException;

import application.CreateNewUser;
import application.EditExistingUser;
import application.ForgotUserName;
import application.ResetPassword;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.DisableProgram;
import universal.Styling;

public class ConfigureListsHub 
{
	public static String listPopulatorToRun = null;
	
	public static void configureListsInitializer(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene) throws SQLException
	{
		mainArea.getChildren().clear();
		
	
		Text configureListsHeader = new Text("Select List To Configure");
		configureListsHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
		configureListsHeader.setFill(Styling.logoGradient());
		VBox.setMargin(configureListsHeader, new Insets(25, 0, 25, 0));
		mainArea.getChildren().add(configureListsHeader);
		
		Button departmentVehicles = new Button ("Department Apparatus");
		departmentVehicles.setOnAction
		(event ->{
			listPopulatorToRun = "departmentVehicles";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
		Button emsCallTypes = new Button("EMS Call Types");
		emsCallTypes.setOnAction
		(event ->{
			listPopulatorToRun = "selectEMSCalltype";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		});
		Button emsDispositions = new Button("EMS Disposition Types");
		emsDispositions.setOnAction
		(event ->{
			listPopulatorToRun = "selectDispositionsService";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		});
		Button emsMAOptions = new Button("EMS Mutual Aid");
		emsMAOptions.setOnAction
		(event ->{
			listPopulatorToRun = "populateEMSMAService";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
		Button fireDepartments = new Button ("FD Mutual Aid");
		fireDepartments.setOnAction
		(event ->{
			listPopulatorToRun = "fdListsService";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
		Button fireDispositions = new Button ("Fire Disposition Types");
		fireDispositions.setOnAction
		(event ->{
			listPopulatorToRun = "fireDisposition";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
		Button gearWashingReasons = new Button ("Gear Washing Reasons");
		gearWashingReasons.setOnAction
		(event ->{
			listPopulatorToRun = "gearWashReasons";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
		Button hospitalDestinations = new Button("Hospital Destinations");
		hospitalDestinations.setOnAction
		(event ->{
			listPopulatorToRun = "selectableDestinations";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
		Button pdOptions = new Button("Police Departments");
		pdOptions.setOnAction
		(event ->{
			listPopulatorToRun = "policeDepartmentsService";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
		Button prLocations = new Button("PR Locations");
		prLocations.setOnAction
		(event ->{
			listPopulatorToRun = "selectablePRLocations";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
		Button trainingTypes = new Button ("Training Types");
		trainingTypes.setOnAction
		(event ->{
			listPopulatorToRun = "selectableMainTrainingTypes";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});

		Button workHourTypes = new Button ("Work Hour Types");
		workHourTypes.setOnAction
		(event ->{
			listPopulatorToRun = "selectableWorkTypes";
			ConfigureListWidow.showWindow( enteredUsername,  userSecurityLevel,  mainArea,  navBar,   listPopulatorToRun);
		
		});
				
		
		
		VBox buttonContainer = new VBox();
		buttonContainer.setAlignment(Pos.TOP_CENTER);

		buttonContainer.getChildren().addAll(
		    departmentVehicles, emsCallTypes, emsDispositions, emsMAOptions,
		    fireDepartments, fireDispositions, gearWashingReasons,
		    hospitalDestinations, pdOptions, prLocations, trainingTypes,
		    workHourTypes
		);

		ScrollPane buttonScrollPane = new ScrollPane(buttonContainer);
		buttonScrollPane.setFitToWidth(true);
		buttonScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
		buttonScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
		buttonScrollPane.setMinHeight(0);
		buttonScrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

		VBox.setVgrow(buttonScrollPane, Priority.ALWAYS);
		mainArea.getChildren().add(buttonScrollPane);
		
		for (javafx.scene.Node node : buttonContainer.getChildren())
		{
			
		    if (node instanceof Button button) {
		        button.setPrefHeight(50);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
		        button.setStyle("-fx-background-color: #82a2bf;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #8eb2d4");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #82a2bf;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #476480;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #8eb2d4;");});
		        button.setTextFill(Color.WHITE);
		        button.setCursor(Cursor.HAND);
		        VBox.setMargin(button, new Insets(15, 0, 15, 0));

		
		    	}
		}
	}
	
}