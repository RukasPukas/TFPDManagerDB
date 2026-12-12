package events;


public class GearWashingCall extends EventInformationSuper 
{
	

    private final String gearWashReasonR;
    private final String gearWashDescriptionR;

    public GearWashingCall(String eventDate, String gearWashReason, String gearWashDescription) 
    {
        super("GEARWASH", eventDate);
        this.gearWashReasonR = gearWashReason;
        this.gearWashDescriptionR = gearWashDescription;


    }

    public String getGearWashReason() {return gearWashReasonR;}
    public String getGearWashDescription() {return gearWashDescriptionR;}

}