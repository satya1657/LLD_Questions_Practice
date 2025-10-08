package Parking_Lot_LLD.dto;

import Parking_Lot_LLD.dto.parkingSpot.ParkingSpot;
import Parking_Lot_LLD.dto.vehicle.Vehicle;
import Parking_Lot_LLD.enums.PaymentStatus;
import Parking_Lot_LLD.enums.TicketStatus;

import java.time.LocalDateTime;

public class Ticket {
    String ticketID;
    Vehicle vehicle;
    ParkingSpot parkingSpot;
    TicketStatus ticketStatus;
    LocalDateTime entryTime;
    LocalDateTime exitTime;
    double amount;
    PaymentStatus paymentStatus;

    public Ticket(String ticketID, Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketID = ticketID;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.ticketStatus = TicketStatus.ACTIVE;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
        this.amount = 0d;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public String getTicketID() {
        return ticketID;
    }

    public void setTicketID(String ticketID) {
        this.ticketID = ticketID;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(TicketStatus ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void viewTicket() {
        System.out.println("Ticket{" +
                "ticketID='" + ticketID + '\'' +
                ", vehicle=" + vehicle +
                ", parkingSpot=" + parkingSpot +
                ", ticketStatus=" + ticketStatus +
                ", entryTime=" + entryTime +
                ", exitTime=" + exitTime +
                ", amount=" + amount +
                ", paymentStatus=" + paymentStatus +
                '}');
    }
}
