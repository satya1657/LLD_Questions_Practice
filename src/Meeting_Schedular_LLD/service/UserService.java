package Meeting_Schedular_LLD.service;

import Meeting_Schedular_LLD.dto.User;
import Meeting_Schedular_LLD.repository.UserRepository;

import java.util.Map;

public class UserService {

    public void getAllUsersCal(){
        Map<String, User> userMap = UserRepository.getUserMap();
        System.out.println("User map Size - "+userMap.size());
        for(String key : userMap.keySet()){
            System.out.println("User : "+key);
            userMap.get(key).getAllMeeting();
        }
    }


}
