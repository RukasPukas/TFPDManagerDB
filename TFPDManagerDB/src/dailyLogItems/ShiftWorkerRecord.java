package dailyLogItems;

public record ShiftWorkerRecord(String worker, String workType,
    String startTime, String endTime, double totalHours)
{
    @Override
    public String toString()
    {
        return worker + " | " + workType + " | "
            + startTime + " - " + endTime + " | "
            + totalHours + " hours";
    }
}