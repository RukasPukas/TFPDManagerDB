package events;



public class PRCall extends EventInformationSuper 
{
	


    private final String prDescriptionR;

    public PRCall(String eventDate, String prDescription) 
    {
        super("PR", eventDate);
        this.prDescriptionR = prDescription;


    }

    public String getPRDescription() {return prDescriptionR;}

}