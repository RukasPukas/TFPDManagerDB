package configureLists;

import java.sql.SQLException;

import application.ForgotPasswordService;
import application.ForgotUsernameService;
import jakarta.mail.MessagingException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import universal.DisableProgram;
import universal.EnableProgram;
import universal.PopulateLists;
import universal.Styling;

public class ConfigureListWidow
{
	 //Establish Stage
    public static void showWindow(String enteredUsername, int userSecurityLevel, VBox mainArea, VBox navBar, String listPopulatorToRun)
    {

        ListView<String> listHolder = (null); //new ListView<>(allPersonell);
        ObservableList<String> listContent = (null);
        Text listHeader = null;
        String headerContent = null;
        
        
        
    	DisableProgram.disableMainWindow(mainArea, navBar);
    	//Establish stage
    	Stage configureListPage = new Stage();
    	Group root = new Group();
    	configureListPage.setOnCloseRequest(event -> {
        event.consume();});
    	configureListPage.setWidth(750);
    	configureListPage.setHeight(750);
    	configureListPage.setResizable(false);
		LinearGradient pagreGradient = new LinearGradient(
		        0, 0,
		        0, 1,
		        true,
		        CycleMethod.NO_CYCLE,
		        new Stop(0, Color.web("#F7FAFC")),
		        new Stop(1, Color.web("#234C6B")));
    	Scene scene = new Scene(root,pagreGradient);
		Image icon = new Image("TFPDLogoFull.jpg");
		configureListPage.getIcons().add(icon);
		
        VBox ListPageVBox = new VBox();
        ListPageVBox.prefWidthProperty().bind(scene.widthProperty());
        ListPageVBox.prefHeightProperty().bind(scene.heightProperty());
        ListPageVBox.setFillWidth(false);
        ListPageVBox.setAlignment(Pos.CENTER);
		
    	if(listPopulatorToRun.equals("departmentVehicles"))
    	{
    		headerContent = "Edit Department Apparatus List";
    		configureListPage.setTitle("Edit Department Vehicles");
    		
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.departmentVehicles());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading apparatus list.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading apparatus list. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	else if(listPopulatorToRun.equals("selectDispositionsService"))
    	{
    		configureListPage.setTitle("Edit EMS Dispositions");
    		headerContent = "Edit EMS Disposition List";
    		
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.selectDispositionsService());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading EMS Disposition list.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading EMS disposition list. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	else if(listPopulatorToRun == "populateEMSMAService")
    	{
    		configureListPage.setTitle("Edit EMS Mutal Aid Options");
    		headerContent = "Edit EMS Mutual Aid List";
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.populateEMSMAService());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading EMS Mutual Aid list.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading EMS disposition list. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	else if(listPopulatorToRun == "fdListsService")
    	{
    		configureListPage.setTitle("Edit Mutual Aid Fire Departments");
    		headerContent = "Edit Fire Department Mutual Aid List";
    		
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.fdListsService());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading FD MutualAid list.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading FD MutualAid list. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	else if(listPopulatorToRun == "fireDisposition")
    	{
    		configureListPage.setTitle("Edit Fire Dispositions");
    		headerContent = "Edit Fire Department Disposition List";
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.fireDisposition());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading FD Disposition list.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading FD Disposition list. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	else if(listPopulatorToRun == "gearWashReasons")
    	{
    		configureListPage.setTitle("Edit Gear Wash Reasons");
    		headerContent = "Edit Gear Wash Reason List";
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.gearWashReasons());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading Gear Wash Reason List.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading Gear Wash Reason List. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	else if(listPopulatorToRun == "selectableDestinations")
    	{
    		configureListPage.setTitle("Edit Hospital Destinations");
    		headerContent = "Edit Hospital Destinations";
    		
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.selectableDestinationsService());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading Hospital Destinations List.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading Hospital Destinations List. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	else if(listPopulatorToRun == "policeDepartmentsService")
    	{
    		configureListPage.setTitle("Edit Available Police Departments");
    		headerContent = "Edit Available Police Departments";
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.policeDepartmentsService());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading Police Department List.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading Police Department List. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	else if(listPopulatorToRun == "selectablePRLocations")
    	{
    		configureListPage.setTitle("Edit Available PR Locations");
    		headerContent = "Edit Available PR Locations";
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.PRLocationService());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading PR Location List.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading PR Location List. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    		
    	}
    	
    	else if(listPopulatorToRun == "selectableMainTrainingTypes")
    	{
    		configureListPage.setTitle("Edit Available Training Types");
    		headerContent = "Edit Available Training Types";
    		try 
    		{
				listContent = FXCollections.observableArrayList(PopulateLists.mainTrainingTypes());
			} 
    		catch (SQLException e) {
				System.out.println("Error loading Training Types List.");
				Alert tableNotFound = new Alert(Alert.AlertType.ERROR);
				tableNotFound.setTitle("Error loading Training Types List. ");
				tableNotFound.setHeaderText("Please contact IT assistance at LukiSoft.");
				tableNotFound.showAndWait();
				return;
			
			}
    	}
    	
    	listHeader = new Text (headerContent);
    	listHolder = new ListView<>(listContent);
    	listHeader.setFill(Styling.logoGradient());
    	listHeader.setFont(Font.font("Menlo",FontWeight.BOLD,24));
        VBox.setMargin(listHeader, new Insets(0, 0, 50, 0));

		

  	
//cancel button
		Button cancelButton = new Button("Cancel");
		cancelButton.setLayoutX(200);
		cancelButton.setFont(Font.font("Menlo", 18));
		cancelButton.setPrefWidth(100);
		cancelButton.setOnMouseEntered(e -> {
			cancelButton.setStyle("-fx-background-color: white;");
		});
		cancelButton.setOnMouseExited(e -> {
			cancelButton.setStyle("-fx-text-fill: #364359;");
		});
		cancelButton.setOnAction(event -> {
		    System.out.println("Forgot User Password Cancel Button Pressed..");
		    EnableProgram.enableMainWindow(mainArea, navBar);
		    configureListPage.close();
		});
		
		ListPageVBox.getChildren().add(listHeader);
		ListPageVBox.getChildren().add(listHolder);
		ListPageVBox.getChildren().add(cancelButton);

		
		
		
//final stage call
		root.getChildren().add(ListPageVBox);
		configureListPage.setScene(scene);
		configureListPage.show();
		
    }
    
}
