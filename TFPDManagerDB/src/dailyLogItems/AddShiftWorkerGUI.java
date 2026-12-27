package dailyLogItems;

import java.sql.SQLException;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import application.PopulatePositionService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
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

public class AddShiftWorkerGUI 
{

	public static void ShiftWorkeGUIWindow(String enteredUsername,
		    int userSecurityLevel, VBox mainArea, VBox navBar,
		    ListView<ShiftWorkerRecord> personnelWorking) throws SQLException
	{
		DisableProgram.disableMainWindow(mainArea, navBar);
	   	Stage addShiftWorkerPage = new Stage();
    	Group root = new Group();
    	addShiftWorkerPage.setOnCloseRequest(event -> {
        event.consume();});
    	addShiftWorkerPage.setWidth(400);
    	addShiftWorkerPage.setHeight(600);
    	addShiftWorkerPage.setResizable(false);
    	
		LinearGradient pagreGradient = new LinearGradient(
		        0, 0,
		        0, 1,
		        true,
		        CycleMethod.NO_CYCLE,
		        new Stop(0, Color.web("#F7FAFC")),
		        new Stop(1, Color.web("#4287f5")));
    	Scene scene = new Scene(root,pagreGradient);
		Image icon = new Image("TFPDLogoFull.jpg");
		addShiftWorkerPage.getIcons().add(icon);
		
        VBox shiftWorkerVBox = new VBox();
        shiftWorkerVBox.prefWidthProperty().bind(scene.widthProperty());
        shiftWorkerVBox.prefHeightProperty().bind(scene.heightProperty());
        shiftWorkerVBox.setFillWidth(false);
        shiftWorkerVBox.setAlignment(Pos.CENTER);
        shiftWorkerVBox.setSpacing(25);
        
        Text headerText = new Text("Add Shift Worker:");
        headerText.setFill(Styling.logoGradient());
        headerText.setFont(Font.font("Menlo",FontWeight.BOLD,24));
        
        Text employeePrompt = new Text("Select Employee:");
        employeePrompt.setFill(Styling.logoGradient());
        employeePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        
        
		ObservableList<String> allPersonnel = null;
		allPersonnel = PopulateLists.allPersonell();
		
		ComboBox<String> availableEmployeeCB = new ComboBox(allPersonnel);
        availableEmployeeCB.setPrefWidth(250);
        availableEmployeeCB.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        
        
        
        Text workTypePrompt = new Text("Shift Type");
        workTypePrompt.setFill(Styling.logoGradient());
        workTypePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        
        
        ObservableList<String> allWorkTypes = null;
        allWorkTypes = PopulateLists.workHourTypes();
        ComboBox<String> availableWorkTypesCB = new ComboBox(allWorkTypes);
        availableWorkTypesCB.setPrefWidth(250);
        availableWorkTypesCB.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        
        
        
        HBox startEndHBox = new HBox();
        Text startTimePrompt = new Text("Start Time:");
        startTimePrompt.setFill(Styling.logoGradient());
        startTimePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        Text endTimePrompt = new Text ("End Time:");
        endTimePrompt.setFill(Styling.logoGradient());
        endTimePrompt.setFont(Font.font("Menlo",FontWeight.BOLD,18));
        
        startEndHBox.setSpacing(100);
        startEndHBox.getChildren().addAll(startTimePrompt, endTimePrompt);
        
        HBox hboxTimes = new HBox();
        ObservableList<String> timeOptions = FXCollections.observableArrayList();

        for (int hour = 0; hour < 24; hour++)
        {
            for (int minute = 0; minute < 60; minute += 15)
            {
                timeOptions.add(String.format("%02d%02d", hour, minute));
            }
        }
        ComboBox<String> startComboBox = new ComboBox(timeOptions);
        startComboBox.setPrefWidth(100);
        startComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        
        ComboBox<String> endComboBox = new ComboBox(timeOptions);
        endComboBox.setPrefWidth(100);
        endComboBox.setStyle("-fx-font-family: 'Menlo';" +"-fx-font-weight: bold;" +"-fx-font-size: 14px;");
        
        hboxTimes.setSpacing(100);
        
        
        hboxTimes.getChildren().add(startComboBox);
        hboxTimes.getChildren().add(endComboBox);
        
        
        
        Button submitButton = new Button("Submit");
        submitButton.setLayoutX(200);
        submitButton.setFont(Font.font("Menlo", 18));
        submitButton.setPrefWidth(150);
        VBox.setMargin(submitButton, new Insets(25,0,0,0));
		submitButton.setOnMouseEntered(e -> {
			submitButton.setStyle("-fx-background-color: white;");
		});
		submitButton.setOnMouseExited(e -> {
			submitButton.setStyle("-fx-text-fill: #364359;");
			
		});
		submitButton.setOnAction(event -> {
		    ShiftWorkerRecord worker = gatherShiftWorker(
		            availableEmployeeCB, availableWorkTypesCB,
		            startComboBox, endComboBox);

		        if (worker == null)
		        {
		            return;
		        }

		        personnelWorking.getItems().add(worker);

		        EnableProgram.enableMainWindow(mainArea, navBar);
		        addShiftWorkerPage.close();
		});
        
		Button cancelButton = new Button("Exit");
		cancelButton.setLayoutX(200);
		cancelButton.setFont(Font.font("Menlo", 18));
		cancelButton.setPrefWidth(150);
		VBox.setMargin(cancelButton, new Insets(25,0,25,0));
		cancelButton.setOnMouseEntered(e -> {
			cancelButton.setStyle("-fx-background-color: white;");
		});
		cancelButton.setOnMouseExited(e -> {
			cancelButton.setStyle("-fx-text-fill: #364359;");
		});
		cancelButton.setOnAction(event -> {
		    System.out.println("Add Worker Cancel Button Pressed..");
		    EnableProgram.enableMainWindow(mainArea, navBar);
		    addShiftWorkerPage.close();
		});
		
        
        shiftWorkerVBox.getChildren().add(headerText);
        shiftWorkerVBox.getChildren().add(employeePrompt);
        shiftWorkerVBox.getChildren().add(availableEmployeeCB);
        shiftWorkerVBox.getChildren().add(workTypePrompt);
        shiftWorkerVBox.getChildren().add(availableWorkTypesCB);
        shiftWorkerVBox.getChildren().add(startEndHBox);
        shiftWorkerVBox.getChildren().add(hboxTimes);
        shiftWorkerVBox.getChildren().add(submitButton);
        shiftWorkerVBox.getChildren().add(cancelButton);
      //final stage call
      		root.getChildren().add(shiftWorkerVBox);
      		addShiftWorkerPage.setScene(scene);
      		addShiftWorkerPage.show();
	}
	
	private static ShiftWorkerRecord gatherShiftWorker(
		    ComboBox<String> employeeCB,
		    ComboBox<String> workTypeCB,
		    ComboBox<String> startCB,
		    ComboBox<String> endCB)
		{
		    String worker = employeeCB.getValue();
		    String workType = workTypeCB.getValue();
		    String startTime = startCB.getValue();
		    String endTime = endCB.getValue();

		    if (worker == null || worker.isBlank())
		    {
		        new Alert(Alert.AlertType.ERROR, "Select an employee.").showAndWait();
		        return null;
		    }

		    if (workType == null || workType.isBlank())
		    {
		        new Alert(Alert.AlertType.ERROR, "Select a shift type.").showAndWait();
		        return null;
		    }

		    if (startTime == null || endTime == null)
		    {
		        new Alert(Alert.AlertType.ERROR, "Select both shift times.").showAndWait();
		        return null;
		    }

		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HHmm");
		    LocalTime start = LocalTime.parse(startTime, formatter);
		    LocalTime end = LocalTime.parse(endTime, formatter);

		    long totalMinutes = Duration.between(start, end).toMinutes();

		    if (totalMinutes <= 0)
		    {
		        totalMinutes += 1440;
		    }

		    double totalHours = totalMinutes / 60.0;

		    return new ShiftWorkerRecord(worker, workType,
		        startTime, endTime, totalHours);
		}
}
