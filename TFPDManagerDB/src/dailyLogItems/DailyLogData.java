package dailyLogItems;

import java.time.LocalDate;
import java.util.List;
import application.EventListRepository.EventListItem;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

public record DailyLogData(
	    String enteredUsername,
	    LocalDate logDate,
	    List<ShiftWorkerRecord> workers,
	    List<EventListItem> events,
	    String notes)
	{
	    public static DailyLogData gatherData(
	        String enteredUsername,
	        DatePicker eventDatePicker,
	        ListView<ShiftWorkerRecord> personnelWorking,
	        ListView<EventListItem> selectedEventList,
	        TextArea dailyNotes)
	    {
	        return new DailyLogData(
	            enteredUsername,
	            eventDatePicker.getValue(),
	            List.copyOf(personnelWorking.getItems()),
	            List.copyOf(selectedEventList.getItems()),
	            dailyNotes.getText().trim()
	        );
	    }
	}