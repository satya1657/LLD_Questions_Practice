package Meeting_Schedular_LLD.dto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MeetingSchedular {
    List<MeetingRoom> meetingRoomList;
    Map<String, User> userMap;
    private static volatile MeetingSchedular meetingSchedular;

    private MeetingSchedular() {
        this.meetingRoomList = new ArrayList<>();
        this.userMap = new HashMap<>();
    }

    public static MeetingSchedular getMeetingSchedularObject(){
        if(meetingSchedular == null){
            synchronized (MeetingSchedular.class){
                if(meetingSchedular == null){
                    meetingSchedular = new MeetingSchedular();
                }
            }
        }
       return meetingSchedular;
    }

    public void addRoom(MeetingRoom meetingRoom){
        this.meetingRoomList.add(meetingRoom);
    }

    public void createUser(String name, User user){
        userMap.put(name , user);
    }

    public void removeRoom(MeetingRoom meetingRoom){
        this.meetingRoomList.remove(meetingRoom);
    }

    public MeetingRoom isRoomAvailable(Interval interval, int capacity){
        for(MeetingRoom meetingRoom : meetingRoomList){
            if(meetingRoom.isRoomAvailableForInterval(interval , capacity))
                return meetingRoom;
        }
        return null;
    }
}
