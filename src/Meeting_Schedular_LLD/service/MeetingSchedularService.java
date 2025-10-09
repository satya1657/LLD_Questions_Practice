package Meeting_Schedular_LLD.service;

import Meeting_Schedular_LLD.dto.*;
import Meeting_Schedular_LLD.repository.MeetingRepository;
import Meeting_Schedular_LLD.repository.UserRepository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class MeetingSchedularService {
    MeetingSchedular meetingSchedular;
    static int meetingId;

    public MeetingSchedularService() {
        this.meetingSchedular = MeetingSchedular.getMeetingSchedularObject();
        meetingId=0;
    }

    public void createSetUp(int totalRooms){
        String[] roomNames = new String[]{"room1","room2","room3","room4","room5","room6","room7","room8","room9","room10"};
        for(int i=1;i<=totalRooms;i++){
            MeetingRoom meetingRoom = new MeetingRoom(i ,roomNames[i-1],i+1);
            meetingSchedular.addRoom(meetingRoom);
        }
        String[] names = new String[]{"ram", "het", "jon","son","mon","don"};
        String[] email = new String[]{"ram@gmail.com", "het@gmail.com", "jon@gmail.com","son@gmail.com","mon@gmail.com","don@gmail.com"};
        for(int i=1;i<=6;i++){
            User user = new User(names[i-1] , email[i-1]);
            meetingSchedular.createUser(names[i-1], user);
            UserRepository.getUserMap().put(names[i-1],user);
        }
        System.out.println("Setup created Successfully..");
    }


    public String scheduleMeeting(Interval interval, List<String> userNames, String host, String description){
        List<User> users = new ArrayList<>();
        Map<String, User> userMap = UserRepository.getUserMap();
        for(String userName:userNames) {
            System.out.println("userName - "+userName);
            users.add(userMap.get(userName));
        }

        User organizer = userMap.get(host);
        MeetingRoom meetingRoom = meetingSchedular.isRoomAvailable(interval , users.size());
        meetingRoom.bookRoom(interval);
        System.out.println("got room ..."+meetingRoom.getRoomName());
        int currentMeetingID = meetingId+1;
        Meeting meeting = new Meeting(currentMeetingID, description, interval, users, meetingRoom);
        organizer.scheduleMeeting(meeting);
        for(User user : users){
            user.scheduleMeeting(meeting);
        }
        MeetingRepository.getMeetingMap().put(currentMeetingID, meeting);
        //send notification to each user
        return "Meeting is scheduled Successfully";
    }
}
