package Meeting_Schedular_LLD.dto;

public class User {
    private final String name;
    private final String email;
    private Calendar calendar;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.calendar = new Calendar();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void scheduleMeeting(Meeting meeting){
        calendar.addMeeting(meeting);
    }

    public void cancelMeeting(Meeting meeting){
        calendar.removeMeeting(meeting);
    }

    public void getAllMeeting(){
        calendar.getAllMeetings();
    }
}
