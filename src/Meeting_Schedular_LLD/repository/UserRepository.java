package Meeting_Schedular_LLD.repository;

import Meeting_Schedular_LLD.dto.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {
    static Map<String, User> userMap;

    public UserRepository() {
        userMap = new HashMap<>();
    }

    public static Map<String, User> getUserMap() {
        return userMap;
    }
}
