package events;


public  class EventInformationSuper 
{
	    private String eventType;
	    private String eventDate;

	    public EventInformationSuper( String eventType, String eventDate)
	    {

	        this.eventType = eventType;
	        this.eventDate = eventDate;
	    }

	    public String getEventType()
	    {
	        return eventType;
	    }
	    
	    public String getEventDate()
	    {
	    	return eventDate;
	    }
}
