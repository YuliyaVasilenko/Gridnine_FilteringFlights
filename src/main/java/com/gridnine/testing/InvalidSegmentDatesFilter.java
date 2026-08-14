package com.gridnine.testing;

/**
 * @author YuliyaVasilenko
 * @version 1.0.0
 * <p>Date 13.08.2026</p>
 * Filter that excludes flights containing any segment where arrival occurs before departure.
 */
public class InvalidSegmentDatesFilter implements FlightFilter {
    @Override
    public boolean exclude(Flight flight) {
        for (Segment segment : flight.getSegments()) {
            if (segment.getArrivalDate().isBefore(segment.getDepartureDate())) {
                return true;
            }
        }
        return false;
    }
}
