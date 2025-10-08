package Parking_Lot_LLD.dto.account;

import Parking_Lot_LLD.account.Account;
import Parking_Lot_LLD.enums.Role;

public class Admin extends Account {
    public Admin(String name, String email) {
        super(name, email, Role.ADMIN);
    }


}
