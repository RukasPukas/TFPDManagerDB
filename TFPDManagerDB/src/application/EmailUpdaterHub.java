package application;

import java.sql.SQLException;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.Styling;

public class EmailUpdaterHub 
{
	public static void showEmailUpdaterHub(String enteredUsername,int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene)
	{
		mainArea.getChildren().clear();
		setUpEmailUpdaterVBox(mainArea, navBar, root, scene);
		setUpEmailUpdaterNavBar(mainArea,  navBar,  root,  scene, userSecurityLevel,enteredUsername);
	}
	
	public static void setUpEmailUpdaterVBox(VBox mainArea, VBox navBar, Group root, Scene scene)
	{
		
		mainArea.setStyle("-fx-background-color: linear-gradient(" + "from 0% 0% to 0% 100%, " + "#FFFFFF 0%, " + "#acd1f2 100%" +");");
		mainArea.setAlignment(Pos.TOP_LEFT);
		mainArea.setPadding(new Insets(10,10,10,10));
		mainArea.layoutXProperty().bind(navBar.prefWidthProperty().add(scene.widthProperty().subtract(navBar.prefWidthProperty()).subtract(mainArea.prefWidthProperty()).divide(2)));
		mainArea.layoutYProperty().bind(navBar.layoutYProperty());
		mainArea.prefWidthProperty().bind(scene.widthProperty().subtract(navBar.prefWidthProperty()).multiply(0.85));
		mainArea.prefHeightProperty().bind(scene.heightProperty().subtract(navBar.layoutYProperty()).multiply(1));
		mainArea.setSpacing(10);
		mainArea.setFillWidth(true);
		mainArea.setAlignment(Pos.TOP_CENTER);
		
	}
	
	
	public static void setUpEmailUpdaterNavBar(VBox mainArea, VBox navBar, Group root, Scene scene, int userSecurityLevel, String enteredUsername)
	{
		
		
		Text emailRecipientHeader = new Text("Configure Email Recipients");
		emailRecipientHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
		emailRecipientHeader.setFill(Styling.logoGradient());
		emailRecipientHeader.setTextOrigin(VPos.TOP);
		mainArea.getChildren().add(emailRecipientHeader);	
		
		VBox emailNavBar = new VBox();
		emailNavBar.setStyle("-fx-background-color: linear-gradient(" + "from 0% 0% to 0% 100%, " + "#234C6B 0%, " + "#0e202e 100%" +");");
		emailNavBar.setPadding(new Insets(20));
		emailNavBar.setSpacing(10);
		emailNavBar.prefWidthProperty().bind(mainArea.widthProperty().multiply(0.1));
		emailNavBar.setAlignment(Pos.TOP_CENTER);
		
		Button gearWashingButton = new Button("Configure Gear Washing Recipients");
		Button dailyLogButton = new Button("Configure Daily Log Recipients");

		
		emailNavBar.getChildren().addAll(gearWashingButton, dailyLogButton);
		for (javafx.scene.Node node : emailNavBar.getChildren()) 
		{
			
		    if (node instanceof Button button) {
		        button.setPrefHeight(50);
		        button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
		        button.setStyle("-fx-background-color: #ebeced;");
		        button.setMaxWidth(300);
		        button.setMaxHeight(50);
		        button.setOnMouseEntered(event -> {button.setStyle("-fx-background-color: #fafdff");});
		        button.setOnMouseExited(event -> {button.setStyle("-fx-background-color: #ebeced;");});
		        button.setOnMousePressed(event -> {button.setStyle("-fx-background-color: #4f7e9e;");});
		        button.setOnMouseReleased(event ->{button.setStyle("-fx-background-color:  #fafdff;");});
		        button.setCursor(Cursor.HAND);

		
		    	}
		}
		

		gearWashingButton.setOnAction(event ->
		{
			String buttonPressed = "GearWashing";
			System.out.println(enteredUsername + " pressed gear washing recipient configuration button.");
			try 
			{
				GenericEmailListWindow.genericEmailWindow( mainArea,  navBar,  root,  scene,  userSecurityLevel, enteredUsername, buttonPressed);
			} 
			catch (SQLException e) 
			{
				   e.printStackTrace();
	    	    new Alert(Alert.AlertType.ERROR, "Failed to load users table..").showAndWait();
	    	    return;
			}
		});
		dailyLogButton.setOnAction(event ->
		{
			String buttonPressed = "DailyLog";
			System.out.println(enteredUsername + " pressed daily log recipient configuration button.");
			try 
			{
				GenericEmailListWindow.genericEmailWindow( mainArea,  navBar,  root,  scene,  userSecurityLevel, enteredUsername, buttonPressed);
			} 
			catch (SQLException e) 
			{
				   e.printStackTrace();
	    	    new Alert(Alert.AlertType.ERROR, "Failed to load users table..").showAndWait();
	    	    return;
			}
		});

		
		
		mainArea.getChildren().add(emailNavBar);
	}
}
