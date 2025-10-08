package Parking_Lot_LLD.dto;



import Parking_Lot_LLD.enums.SpotType;

import java.util.Map;

public class DisplayBoard {
    Map<SpotType, Integer> availabilityMap;

    public DisplayBoard(Map<SpotType, Integer> availabilityMap) {
        this.availabilityMap = availabilityMap;
    }

    public void updateDisplayBoard(Map<SpotType, Integer> availabilityMap) {
        this.availabilityMap = availabilityMap;
    }

    public void displayBoard(int floor) {
        System.out.println("DisplayBoard Floor:"+floor+"{" + "  AvailabilityMap=" + availabilityMap + '}');
    }
}
