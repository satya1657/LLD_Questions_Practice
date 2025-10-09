package Meeting_Schedular_LLD.service;

import Meeting_Schedular_LLD.repository.MeetingRepository;
import Meeting_Schedular_LLD.repository.MeetingRoomRepository;
import Meeting_Schedular_LLD.repository.UserRepository;

public class InMemoryService {
    public InMemoryService() {
        MeetingRoomRepository meetingRoomRepository = new MeetingRoomRepository();
        UserRepository userRepository = new UserRepository();
        MeetingRepository meetingRepository = new MeetingRepository();
    }
}
