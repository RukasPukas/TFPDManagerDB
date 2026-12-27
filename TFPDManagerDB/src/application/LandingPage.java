package application;
import bulletin.BulletinHub;
import bulletin.ReturnBulletinInfoService;
import events.EventHub;


import java.sql.SQLException;

import application.EventListRepository.EventListItem;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import universal.Styling;

public class LandingPage 
{
	public static void landingPage(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, Group root, Scene scene) throws SQLException
	{
		mainArea.getChildren().clear();
		UserOptionsHub.setUpUserOptionVBox(mainArea, navBar, root, scene);

		HBox landingContent = new HBox();
		landingContent.setSpacing(50);
		landingContent.setAlignment(Pos.TOP_CENTER);
		
		//----------------------------------------------------LEFT COLUMN -------------------------------------------------
		
		VBox bulletinColumn = new VBox();
		bulletinColumn.setSpacing(10);
		bulletinColumn.setAlignment(Pos.TOP_CENTER);


		VBox bulletinBoard = new VBox();
		bulletinBoard.setStyle("-fx-background-color: linear-gradient(" +"from 0% 0% to 0% 100%, " +"#234C6B 0%, " +"#0e202e 100%" +");" +"-fx-background-radius: 15;");
		bulletinBoard.setPrefSize(350, 575);
		bulletinBoard.setAlignment(Pos.CENTER);
		bulletinBoard.setFillWidth(false);
		

		
		String populateBulletinBoard = ReturnBulletinInfoService.returnBulletinInfo();
		
		TextArea bulletinTextArea = new TextArea(populateBulletinBoard);
		bulletinTextArea.setEditable(false);
		bulletinTextArea.setFont(Font.font("Menlo",FontWeight.BOLD,14));
		bulletinTextArea.prefWidthProperty().bind(bulletinBoard.widthProperty().multiply(0.95));
		bulletinTextArea.prefHeightProperty().bind(bulletinBoard.heightProperty().multiply(0.95));
		bulletinTextArea.setFocusTraversable(false);
		bulletinTextArea.setMouseTransparent(true);
		bulletinTextArea.setWrapText(true);

		bulletinBoard.getChildren().add(bulletinTextArea);


		Text bulletinHeader = new Text("Bulletin Board");
		bulletinHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
		bulletinHeader.setFill(Styling.logoGradient());
		
		Button bulletinButton = new Button("Post To Bulletin Board");
		bulletinButton.setOnAction(event -> 
		{
			System.out.println(enteredUsername+ " pressed post to bulletin board button.");
			try 
			{
				BulletinHub.bulletinHub( enteredUsername,  userSecurityLevel,  mainArea,  navBar,  root,  scene);
			} 
			catch (SQLException e)
			{
				Alert failToLoadUsers = new Alert(Alert.AlertType.ERROR);
				failToLoadUsers.setTitle("Error populating users from database. ");
				failToLoadUsers.setHeaderText("Please contact IT assistasnce at LukiSoft.");
				failToLoadUsers.showAndWait();
				return;

			}
		});

		bulletinColumn.getChildren().addAll(bulletinHeader,bulletinBoard,bulletinButton);
		
		//------------------------------------------------END LEFT COLUMN---------------------------------------------------

		//----------------------------------------------------RIGHT COLUMN -------------------------------------------------		
		
		VBox eventColumn = new VBox();
		eventColumn.setSpacing(10);
		eventColumn.setAlignment(Pos.TOP_CENTER);
		
		VBox eventBoard = new VBox();
		eventBoard.setStyle("-fx-background-color: linear-gradient(" +"from 0% 0% to 0% 100%, " +"#234C6B 0%, " +"#0e202e 100%" +");" +"-fx-background-radius: 15;");
		eventBoard.setPrefSize(350, 575);
		eventBoard.setPadding(new Insets(10));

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
		VBox.setVgrow(eventList, Priority.ALWAYS);
		eventBoard.getChildren().add(eventList);
		
		
		Text eventHeader = new Text("Event Log");
		eventHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
		eventHeader.setFill(Styling.logoGradient());
		
		Button eventButton = new Button("Add Event");
		eventButton.setOnAction(event -> 
			{
				System.out.println(enteredUsername + " pressed add event button.");
				EventHub.eventHubInitializer( enteredUsername,  userSecurityLevel,  mainArea,  navBar,  root,  scene);
			});


		eventColumn.getChildren().addAll(eventHeader,eventBoard,eventButton);
		
		//------------------------------------------------END RIGHT COLUMN---------------------------------------------------
		
		landingContent.getChildren().addAll(bulletinColumn, eventColumn);
		
		mainArea.getChildren().add(landingContent);
		
		Button[] landingPageButtons = 
				{
		        bulletinButton, eventButton
		        };

		for (Button button : landingPageButtons) 
		{
			
		    button.setPrefHeight(50);
		    button.setFont(Font.font("Menlo", FontWeight.BOLD, 16));
		    button.setStyle("-fx-background-color: #ebeced;");
		    button.setMaxWidth(350);
		    button.setMaxHeight(50);

		    button.setOnMouseEntered(event ->
		            button.setStyle("-fx-background-color: #fafdff;"));

		    button.setOnMouseExited(event ->
		            button.setStyle("-fx-background-color: #ebeced;"));

		    button.setOnMousePressed(event ->
		            button.setStyle("-fx-background-color: #4f7e9e;"));

		    button.setOnMouseReleased(event ->
		            button.setStyle("-fx-background-color: #fafdff;"));

		    button.setCursor(Cursor.HAND);
		}
		
		    	


	}
}
