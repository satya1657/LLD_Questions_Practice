package Meeting_Schedular_LLD.dto;

import Meeting_Schedular_LLD.enums.RSVPStatus;

import java.util.HashMap;
import java.util.*;

public class Meeting {
    int meetingID;
    String description;
    Interval duration;
    Map<User, RSVPStatus> userRSVPStatusMap;
    MeetingRoom meetingRoom;

    public Meeting(int meetingID, String description, Interval duration, List<User> userList, MeetingRoom meetingRoom) {
        this.meetingID = meetingID;
        this.description = description;
        this.duration = duration;
        this.userRSVPStatusMap = new HashMap<>();
        this.meetingRoom = meetingRoom;
        for(User user: userList)
            this.userRSVPStatusMap.put(user , RSVPStatus.PENDING);
    }

    public void userAcceptMeeting(User user){
        if( this.userRSVPStatusMap.containsKey(user)) {
            this.userRSVPStatusMap.put(user, RSVPStatus.ACCEPTED);
            System.out.println("Access Successfully");
        }
        else
            System.out.println("No Such User Found");
    }

    public void userRejectMeeting(User user){
        if( this.userRSVPStatusMap.containsKey(user)) {
            this.userRSVPStatusMap.put(user, RSVPStatus.REJECTED);
            System.out.println("Rejected Successfully");
        }
        else
            System.out.println("No Such User Found");
    }

    public void addParticipant(User user){
        this.userRSVPStatusMap.put(user,RSVPStatus.PENDING);
        //send invitation to the user
    }

    public void removeParticipant(User user){
        this.userRSVPStatusMap.remove(user);
        //send cancel notification to the user
    }

    public void changeMeetingTime(Interval interval){
        this.duration = interval;
    }

    public void changeMeetingRoom(MeetingRoom meetingRoom){
        this.meetingRoom = meetingRoom;
    }

    public void displayMeeting() {
        System.out.println("Meeting{" +
                "meetingID=" + meetingID +
                ", description='" + description + '\'' +
                ", duration=" + duration.toString() +
                ", userRSVPStatusMap=" + userRSVPStatusMap +
                ", meetingRoom=" + meetingRoom.toString() +
                '}');
    }
}
