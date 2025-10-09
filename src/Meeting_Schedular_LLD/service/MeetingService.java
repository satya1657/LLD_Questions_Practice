package Meeting_Schedular_LLD.service;

import Meeting_Schedular_LLD.dto.Meeting;
import Meeting_Schedular_LLD.dto.User;
import Meeting_Schedular_LLD.repository.MeetingRepository;
import Meeting_Schedular_LLD.repository.UserRepository;

public class MeetingService {
    public void addUserToMeeting(int id, String user){
        Meeting meeting = MeetingRepository.getMeetingMap().get(id);
        User userObj = UserRepository.getUserMap().get(user);
        meeting.addParticipant(userObj);
        userObj.scheduleMeeting(meeting);
        System.out.println("User "+user+" add successfully to the Meeting - "+id);
    }

    public void removeUserFromMeeting(int id, String user){
        Meeting meeting = MeetingRepository.getMeetingMap().get(id);
        User userObj = UserRepository.getUserMap().get(user);
        meeting.removeParticipant(userObj);
        userObj.cancelMeeting(meeting);
        System.out.println("User "+user+" remove successfully From the Meeting - "+id);
    }

    public void acceptMeetingForUser(int id, String user){
        Meeting meeting = MeetingRepository.getMeetingMap().get(id);
        User userObj = UserRepository.getUserMap().get(user);

        meeting.userAcceptMeeting(userObj);
        System.out.println("User "+user+" remove successfully From the Meeting - "+id);
    }

    public void rejectMeetingForUser(int id, String user){
        Meeting meeting = MeetingRepository.getMeetingMap().get(id);
        User userObj = UserRepository.getUserMap().get(user);
        meeting.userRejectMeeting(userObj);
        userObj.cancelMeeting(meeting);
        System.out.println("User "+user+" remove successfully From the Meeting - "+id);
    }
}
