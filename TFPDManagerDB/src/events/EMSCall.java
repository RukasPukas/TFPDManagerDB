package events;

public class EMSCall extends EventInformationSuper 
{
    private final String runNumberYearR;
    private final String runNumberR;
    private final int callTimeR;
    private final String apparatusR;
    private final String callLeadR;
    private final String additionalPersonnelR;
    private final String mutualAidGivenReceivedR;
    private final String mutualAidSourceR;
    private final String pdRequestR;
    private final String pdRequestSourceR;
    private final String dispositionR;
    private final String destinationR;
    private final String callTypeR;
    private final String roscAchievedR;
    private final String fireAssistanceR;

    public EMSCall(String eventDate, String runNumberYear, String runNumber,
                   int callTime, String apparatus, String callLead, String additionalPersonnel,
                   String mutualAidGivenReceived, String mutualAidSource,
                   String pdRequest, String pdRequestSource,
                   String disposition, String destination, String callType, String roscAchieved, String fireAssistance) {
        super("EMS", eventDate);
        this.runNumberYearR = runNumberYear;
        this.runNumberR = runNumber;
        this.callTimeR = callTime;
        this.apparatusR = apparatus;
        this.callLeadR = callLead;
        this.additionalPersonnelR = additionalPersonnel;
        this.mutualAidGivenReceivedR = mutualAidGivenReceived;
        this.mutualAidSourceR = mutualAidSource;
        this.pdRequestR = pdRequest;
        this.pdRequestSourceR = pdRequestSource;
        this.dispositionR = disposition;
        this.destinationR = destination;
        this.callTypeR = callType;
        this.roscAchievedR = roscAchieved;
        this.fireAssistanceR = fireAssistance;
    }

    public String getRunNumberYear() { return runNumberYearR; }
    public String getRunNumber() { return runNumberR; }
    public int getCallTime() { return callTimeR; }
    public String getApparatus() { return apparatusR; }
    public String getCallLead() { return callLeadR; }
    public String getAdditionalPersonnel() {return additionalPersonnelR;}
    public String getMutualAidGivenReceived() { return mutualAidGivenReceivedR; }
    public String getMutualAidSource() { return mutualAidSourceR; }
    public String getPdRequest() { return pdRequestR; }
    public String getPdRequestSource() { return pdRequestSourceR; }
    public String getDisposition() { return dispositionR; }
    public String getDestination() { return destinationR; }
    public String getCallType() {return callTypeR;}
    public String getRosc() {return roscAchievedR;}
    public String getFireAssistance() {return fireAssistanceR;}
}