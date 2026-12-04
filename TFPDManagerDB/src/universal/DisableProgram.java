package universal;

import javafx.scene.layout.VBox;

public class DisableProgram
{
	public static void disableMainWindow(VBox mainArea, VBox navBar)
	{
		mainArea.setDisable(true);
		navBar.setDisable(true);
		
	}
}
