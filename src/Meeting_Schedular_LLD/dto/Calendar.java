package Meeting_Schedular_LLD.dto;

import java.util.ArrayList;
import java.util.List;

public class Calendar {
    private List<Meeting> meetingList;

    public Calendar() {
        this.meetingList = new ArrayList<>();
    }

    public void addMeeting(Meeting meeting){
        this.meetingList.add(meeting);
    }

    public void removeMeeting(Meeting meeting){
        this.meetingList.remove(meeting);
    }

    public void getAllMeetings(){
        int count = 1;
        for (Meeting meeting: meetingList) {
            System.out.println("Meeting ----------- "+count);
            meeting.displayMeeting();
        }

    }
}
