package Meeting_Schedular_LLD.dto;

import Meeting_Schedular_LLD.utils.Utility;

import java.util.ArrayList;
import java.util.List;

public class MeetingRoom {
    int roomID;
    String roomName;
    int capacity;
    List<Interval> bookedIntervals;
    static Utility utility = new Utility();

    public MeetingRoom(int roomID, String roomName, int capacity) {
        this.roomID = roomID;
        this.roomName = roomName;
        this.capacity = capacity;
        this.bookedIntervals = new ArrayList<>();
    }

    public String getRoomName() {
        return roomName;
    }

    public boolean isRoomAvailableForInterval(Interval interval, int capacity){
        if(capacity > this.capacity)
            return false;

        for (Interval temp_interval: bookedIntervals){
            if(utility.areIntervalsOverlapping(temp_interval, interval))
                return false;
        }
        return true;
    }

    public void bookRoom(Interval interval){
        this.bookedIntervals.add(interval);
    }

    @Override
    public String toString() {
        return "MeetingRoom{" +
                "roomID=" + roomID +
                ", roomName='" + roomName + '\'' +
                ", capacity=" + capacity +
                ", bookedIntervals=" + bookedIntervals +
                '}';
    }
}
