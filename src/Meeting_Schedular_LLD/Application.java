package Meeting_Schedular_LLD;

import Meeting_Schedular_LLD.dto.Interval;
import Meeting_Schedular_LLD.service.InMemoryService;
import Meeting_Schedular_LLD.service.MeetingSchedularService;
import Meeting_Schedular_LLD.service.MeetingService;
import Meeting_Schedular_LLD.service.UserService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InMemoryService inMemoryService = new InMemoryService();
        MeetingSchedularService meetingSchedularService = new MeetingSchedularService();
        UserService userService  = new UserService();
        MeetingService meetingService = new MeetingService();
        while(true){
            String[] command = sc.nextLine().trim().split(" ");
//            "ram", "het", "jon","son","mon","don"
            switch(command[0]){
                case "CREATE_SETUP":
                    meetingSchedularService.createSetUp(10);
                    break;
                case "SCHEDULE_MEETING":
                    List<String> users = Arrays.asList("het", "ram", "jon");
                    Interval interval = new Interval(LocalDateTime.now() , LocalDateTime.now().plusHours(2));
                    meetingSchedularService.scheduleMeeting(interval, users,"don","Meeting to test");
                    break;
                case "VIEW_CALENDAR":
                    userService.getAllUsersCal();
                    break;
                case "ADD_USER_TO_MEETING": //ADD_USER_TO_MEETING 1 mon
                    int id = Integer.parseInt(command[1]);
                    String user = command[2];
                    meetingService.addUserToMeeting(id, user);
                    break;
                case "REMOVE_USER_FROM_MEETING": //REMOVE_USER_FROM_MEETING 1 ram
                    int meetingID = Integer.parseInt(command[1]);
                    String user2 = command[2];
                    meetingService.removeUserFromMeeting(meetingID, user2);
                    break;

                case "USER_ACCEPTED": // USER_ACCEPTED 1 het
                    int meetingID1 = Integer.parseInt(command[1]);
                    String user3 = command[2];
                    meetingService.acceptMeetingForUser(meetingID1, user3);
                    break;

                case "USER_REJECTED": //USER_REJECTED 1 ram
                    int meetingID2 = Integer.parseInt(command[1]);
                    String user4 = command[2];
                    meetingService.rejectMeetingForUser(meetingID2, user4);
                    break;

                default:
                    System.out.println("Invalid command:"+command[0]);

            }
        }
    }
}
