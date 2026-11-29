package universal;

import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

public class Styling
{
	public static LinearGradient logoGradient()
	{
		LinearGradient logoTextGradient = new LinearGradient(0, 0,0, 1,true,CycleMethod.NO_CYCLE,new Stop(0, Color.web("#39414d")),new Stop(1, Color.web("#4872b5")));
		return logoTextGradient;
	}
	
	public static LinearGradient fireGradient()
	{
		LinearGradient fireTextGradient = new LinearGradient(0, 0,0, 1,true,CycleMethod.NO_CYCLE,new Stop(0, Color.web("#39414d")),new Stop(1, Color.web("#f20a21")));
		return fireTextGradient;
	}
	
	public static LinearGradient trainingGradient()
	{
		LinearGradient trainingTextGradient = new LinearGradient(0, 0,0, 1,true,CycleMethod.NO_CYCLE,new Stop(0, Color.web("#39414d")),new Stop(1, Color.web("#a39f1a")));
		return trainingTextGradient;
	}
	
	public static LinearGradient gearWashGradient()
	{
		LinearGradient gearWashTextGradient = new LinearGradient(0, 0,0, 1,true,CycleMethod.NO_CYCLE,new Stop(0, Color.web("#535453")),new Stop(1, Color.web("#6f706f")));
		return gearWashTextGradient;
	}
	
	public static LinearGradient PRGradient()
	{
		LinearGradient PRTextGradient = new LinearGradient(0, 0,0, 1,true,CycleMethod.NO_CYCLE,new Stop(0, Color.web("#a75bc7")),new Stop(1, Color.web("#ce73f5")));
		return PRTextGradient;
	}
}
