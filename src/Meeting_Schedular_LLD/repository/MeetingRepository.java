package Meeting_Schedular_LLD.repository;

import Meeting_Schedular_LLD.dto.Meeting;

import java.util.HashMap;
import java.util.Map;

public class MeetingRepository {
    static Map<Integer , Meeting> meetingMap;

    public MeetingRepository() {
        meetingMap = new HashMap<>();
    }

    public static Map<Integer, Meeting> getMeetingMap() {
        return meetingMap;
    }
}
