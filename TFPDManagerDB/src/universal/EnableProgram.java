package universal;

import javafx.scene.layout.VBox;

public class EnableProgram 
{
	public static void enableMainWindow(VBox mainArea, VBox navBar)
	{
		mainArea.setDisable(false);
		navBar.setDisable(false);
	}

}
