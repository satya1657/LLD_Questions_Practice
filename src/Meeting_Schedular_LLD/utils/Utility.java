package Meeting_Schedular_LLD.utils;

import Meeting_Schedular_LLD.dto.Interval;

public class Utility {

    public boolean areIntervalsOverlapping(Interval first, Interval second){
        return (first.getStartTime().isBefore(second.getEndTime()))
                && (second.getStartTime().isBefore(first.getEndTime()));
    }
}
