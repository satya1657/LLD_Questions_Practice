package ParkingLotLLD.dto.account;

import ParkingLotLLD.dto.enums.Role;

public class Admin extends Account{
    public Admin(String name, String email) {
        super(name, email, Role.ADMIN);
    }


}
