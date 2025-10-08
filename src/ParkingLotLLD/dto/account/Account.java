package ParkingLotLLD.dto.account;

import ParkingLotLLD.dto.enums.Role;

public abstract class Account {
    String name;
    String email;
    Role role;

    public Account(String name, String email, Role role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
