package events;


public class GearWashingCall 
{
	
	private final String submittingUserR;
	private final String gearWashDateR;
    private final String gearWashReasonR;
    private final String gearWashDescriptionR;

    public GearWashingCall(String submittingUser, String gearWashDate, String gearWashReason, String gearWashDescription) 
    {
        this.submittingUserR = submittingUser;
        this.gearWashDateR = gearWashDate;
        this.gearWashReasonR = gearWashReason;
        this.gearWashDescriptionR = gearWashDescription;


    }
    public String getSubmittingUser() {return submittingUserR;}
    public String getGearWashDate() {return gearWashDateR;}
    public String getGearWashReason() {return gearWashReasonR;}
    public String getGearWashDescription() {return gearWashDescriptionR;}

}