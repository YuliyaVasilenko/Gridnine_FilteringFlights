package com.gridnine.testing;

import java.time.Duration;
import java.util.List;

/**
 * @author YuliyaVasilenko
 * @version 1.0.0
 * <p>Date 13.08.2026</p>
 * Filter that excludes flights where the total ground time between segments exceeds a fixed maximum.
 * Ground time is the interval between the arrival of one segment and the departure of the next one.
 * Negative ground times (where the next departure is before the previous arrival) counting as incorrect flight
 * and that flight should be excluded.
 */
public class LongGroundTimeFilter implements FlightFilter {
    private final Duration maxGroundTime;

    /**
     * Creates a filter with the specified maximum allowed ground time.
     *
     * @param maxGroundTime the maximum allowed total ground time; must be non-negative
     * @throws IllegalArgumentException if maxGroundTime is negative
     */
    public LongGroundTimeFilter(Duration maxGroundTime) {
        if (maxGroundTime.isNegative()) {
            throw new IllegalArgumentException("maxGroundTime must be non-negative");
        }
        this.maxGroundTime = maxGroundTime;
    }

    @Override
    public boolean exclude(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() <= 1) {
            return false;
        }

        Duration totalGroundTime = Duration.ZERO;
        for (int i = 0; i < segments.size() - 1; i++) {
            Segment current = segments.get(i);
            Segment next = segments.get(i + 1);

            Duration groundTime = Duration.between(current.getArrivalDate(), next.getDepartureDate());
            if (groundTime.isNegative()) {
                return true;
            }

            totalGroundTime = totalGroundTime.plus(groundTime);
            if (totalGroundTime.compareTo(maxGroundTime) > 0) {
                return true;
            }
        }

        return false;
    }
}

