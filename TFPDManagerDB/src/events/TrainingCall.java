package events;





public class TrainingCall extends EventInformationSuper 
{
	
    private final float callTimeR;
    private final String trainingTypeR;
    private final String callLeadR;
    private final String additionalPersonnelR;


    public TrainingCall(String eventDate, String trainingType, float callTime, String callLead, String additionalPersonnel,
                   String pdRequest, String pdRequestSource, String disposition) 
    {
        super("TRAINING", eventDate);
        this.trainingTypeR = trainingType;
        this.callTimeR = callTime;
        this.callLeadR = callLead;
        this.additionalPersonnelR = additionalPersonnel;

    }

    public String getTrainingType() {return trainingTypeR;}
    public float getCallTime() { return callTimeR; }
    public String getCallLead() { return callLeadR; }
    public String getAdditionalPersonnel() {return additionalPersonnelR;}

}