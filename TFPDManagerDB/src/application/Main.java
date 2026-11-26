package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class Main extends Application {


	
	public static void main(String[] args) {
		launch(args); //static method inherited from the Application parent class
	}

	
	public void start(Stage launchStage) throws Exception {
		
		
//Here is the scene/root/stage (GUI) set up
		Group root = new Group(); // A root is the objects that make up the scene
		LinearGradient pagreGradient = new LinearGradient(
		        0, 0,
		        0, 1,
		        true,
		        CycleMethod.NO_CYCLE,
		        new Stop(0, Color.web("#F7FAFC")),
		        new Stop(1, Color.web("#234C6B")));
		Scene scene = new Scene(root,pagreGradient); //A scene is comparable to a panel
		Image icon = new Image("TFPDLogoFull.jpg");
		launchStage.getIcons().add(icon);
		launchStage.setTitle("Welcome to TFPD Manager DB");
		launchStage.setResizable(false);
		launchStage.setWidth(500);
		launchStage.setHeight(750);
		
		
//set tfpdHeaderText
		Text tfpdHeaderText = new Text();
		tfpdHeaderText.setText("TFPD Manager DB");
		tfpdHeaderText.setFont(Font.font("Menlo", FontWeight.BOLD, 44));
		tfpdHeaderText.setY(50);
		LinearGradient logoTextGradient = new LinearGradient(
		        0, 0,
		        0, 1,
		        true,
		        CycleMethod.NO_CYCLE,
		        new Stop(0, Color.web("#39414d")),
		        new Stop(1, Color.web("#4872b5")));
		tfpdHeaderText.setFill(logoTextGradient);
		tfpdHeaderText.setX((500 - tfpdHeaderText.getLayoutBounds().getWidth()) / 2);
		tfpdHeaderText.setY(60);
		root.getChildren().add(tfpdHeaderText);
		
		
		
//set TFPD Logo Image onto scene
		Image logoImage = new Image("TFPDLogoFull.jpg");
		ImageView logoView = new ImageView(logoImage);
		logoView.setFitWidth(200);
		logoView.setPreserveRatio(true);
		logoView.setLayoutX(150);
		logoView.setLayoutY(100);
		// Determine the displayed height based on image ratio
		double logoHeight = 200 * logoImage.getHeight() / logoImage.getWidth();
		// Rounded clip will round the corners
		Rectangle clip = new Rectangle(200, logoHeight);
		clip.setArcWidth(30);
		clip.setArcHeight(30);
		logoView.setClip(clip);
		root.getChildren().add(logoView);
		
		
//Line section
		Line divisionLine = new Line();
		divisionLine.setStartX(40);
		divisionLine.setStartY(350);
		divisionLine.setEndX(460);
		divisionLine.setEndY(350);
		divisionLine.setStrokeWidth(5);
		divisionLine.setStroke(Color.web("#364e75"));
		root.getChildren().add(divisionLine);
		
		
		
		
		
//login area rectangle
		Rectangle loginRectangle = new Rectangle();
		loginRectangle.setX(65);
		loginRectangle.setY(375);
		loginRectangle.setHeight(250);
		loginRectangle.setWidth(360);
		LinearGradient loginGradient = new LinearGradient(
		        0, 0,
		        0, 1,
		        true,
		        CycleMethod.NO_CYCLE,
		        new Stop(0, Color.web("#f7f8fa")),
		        new Stop(1, Color.web("#b6b9bf")));
		loginRectangle.setFill(loginGradient);
		loginRectangle.setArcWidth(30);
		loginRectangle.setArcHeight(30);
		loginRectangle.setStroke(Color.BLACK);
		root.getChildren().add(loginRectangle);
		
//set loginPrompt
		Text loginPrompt = new Text();
		loginPrompt.setText("User Name");
		loginPrompt.setFont(Font.font("Menlo", FontWeight.BOLD, 18));
		loginPrompt.setFill(Color.web("#364359"));
		loginPrompt.setX((200));
		loginPrompt.setY(400);
		root.getChildren().add(loginPrompt);
		
		
//login field
		TextField loginTF = new TextField();
		loginTF.setLayoutX(120);
		loginTF.setLayoutY(425);
		loginTF.setPrefWidth(250);
		root.getChildren().add(loginTF);
		
//forgot username button
		Button forgotUserNameButton = new Button("?");
		forgotUserNameButton.setLayoutX(380);
		forgotUserNameButton.setFont(Font.font("Menlo", 18));
		forgotUserNameButton.setLayoutY(415);
		forgotUserNameButton.setPrefWidth(10);
		forgotUserNameButton.setOnAction(event -> {
		    System.out.println("Forgot User Name Button Pressed.");
		    ForgotUserName.showWindow(launchStage);
		    launchStage.close();
		    
		});
		root.getChildren().add(forgotUserNameButton);
		
		
		
		
// password prompt
		Text passwordPrompt = new Text();
		passwordPrompt.setText("Password");
		passwordPrompt.setFont(Font.font("Menlo", FontWeight.BOLD, 18));
		passwordPrompt.setY(50);
		passwordPrompt.setFill(Color.web("#364359"));
		passwordPrompt.setX((205));
		passwordPrompt.setY(500);
		root.getChildren().add(passwordPrompt);
		
//login field
		PasswordField passwordTF = new PasswordField();
		passwordTF.setLayoutX(120);
		passwordTF.setLayoutY(525);
		passwordTF.setPrefWidth(250);
		passwordTF.isFocused();
		
		root.getChildren().add(passwordTF);
		
		
		
//forgot password button
		Button forgotPWButton = new Button("?");
		forgotPWButton.setLayoutX(380);
		forgotPWButton.setFont(Font.font("Menlo", 18));
		forgotPWButton.setLayoutY(515);
		forgotPWButton.setPrefWidth(10);
		forgotPWButton.setOnAction(event -> {
			System.out.println("Forgot User Password Button Pressed.");
			ForgotPassword.showWindow(launchStage);
		    launchStage.close();
		});
		root.getChildren().add(forgotPWButton);
		
		
//login button
		Button loginButton = new Button("Login");
		loginButton.setLayoutX(210);
		loginButton.setFont(Font.font("Menlo", 18));
		loginButton.setLayoutY(565);
		loginButton.setPrefWidth(75);
		loginButton.setStyle("-fx-text-fill: #364359;");
		loginButton.setOnMouseEntered(e -> {
		    loginButton.setStyle("-fx-background-color: white;");
		    loginButton.setCursor(Cursor.HAND);
		});
		loginButton.setOnMouseExited(e -> {
		    loginButton.setStyle("-fx-text-fill: #364359;");
		});
		loginButton.setOnAction(event -> {
//-------------------------------------**Login Authentication Gather**-------------------------------------
			String enteredUsername = loginTF.getText().toUpperCase();
			String enteredPassword = passwordTF.getText();
			System.out.println("Login Button Pressed..");
			
			try {
					boolean validLoginUserName = 
							UserNameAuthenticator.ReturnUserName(enteredUsername);
						
//Progress to password verification if username correct 
					if(validLoginUserName)
					{
						//Printout user credentials
						System.out.println("Successfully found user name.");
						int userSecurityLevel = ReturnAccountInformationSerivce.ReturnSecurityLevel(enteredUsername);
						System.out.println("User name is: " + enteredUsername);
						System.out.println("User Security level is: " + userSecurityLevel);		
						
							
						try {
							
							
							boolean validLoginPassword = 
									LoginAuthenticator.credentialsAreValid(enteredUsername,enteredPassword);
							
							if(validLoginPassword)
							{
								System.out.println("Successfully found user with password credentials.");
								//Initialize Main Hub!
								UserLoginTimeStampService.recordSuccessfulLogin(enteredUsername);
						        MainHub.showWindow(enteredUsername, userSecurityLevel);
						        
						        launchStage.close();
							}
							else
							{
								System.out.println("User password incorrect.");
						    	Alert userPasswordIncorrect = new Alert(AlertType.INFORMATION);
						    	userPasswordIncorrect.setTitle("INCORRECT PASSWORD");
						    	userPasswordIncorrect.setHeaderText("ATTENTION:");
						    	userPasswordIncorrect.setContentText("The PASSWORD entered is not for this account.");
						    	userPasswordIncorrect.showAndWait();
								return;
							}
						}
						catch(SQLException exception)
						{
							System.out.println("Database connection error.");
						}
						
					}
					else
					{
						System.out.println("User name not found or incorrect.");
				    	Alert userNameNotFoundAlert = new Alert(AlertType.INFORMATION);
				    	userNameNotFoundAlert.setTitle("USERNAME NOT FOUND");
				    	userNameNotFoundAlert.setHeaderText("ATTENTION:");
				    	userNameNotFoundAlert.setContentText("The USERNAME entered was not found.");
				    	userNameNotFoundAlert.showAndWait();
						return;
					}
				}
			catch  (SQLException exception){
				System.out.println("Database connection error.");
			}
//-------------------------------------**Login Authentication Gather**-------------------------------------
			
		});

		root.getChildren().add(loginButton);
		
		
//--------------------------------------**DB Connection TEST**------------------------------------------
		try (Connection connection = DatabaseConnection.getConnection()) {

		    System.out.println("Successfully connected to MySQL!");
		    System.out.println("Database: " + connection.getCatalog());

		} catch (SQLException exception) {

		    System.err.println("Could not connect to MySQL:");
		    exception.printStackTrace();
		}
//--------------------------------------**DB Connection TEST**------------------------------------------
		
		
		



		launchStage.setScene(scene);
		
		launchStage.show(); //this should be the last step in the start method.
		

		
	}
}
