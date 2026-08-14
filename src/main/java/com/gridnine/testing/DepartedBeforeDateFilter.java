package com.gridnine.testing;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author YuliyaVasilenko
 * @version 1.0.0
 * <p>Date 13.08.2026</p>
 * Filter that excludes flights whose first segment departs before a fixed date.
 */
public class DepartedBeforeDateFilter implements FlightFilter {
    private final LocalDateTime dateBefore;

    /**
     * Creates a filter that excludes flights departing before the specified date.
     *
     * @param dateBefore the threshold date; must not be null
     * @throws NullPointerException if dateBefore is null
     */
    public DepartedBeforeDateFilter(LocalDateTime dateBefore) {
        this.dateBefore = Objects.requireNonNull(dateBefore, "dateBefore must not be null");
    }

    @Override
    public boolean exclude(Flight flight) {
        LocalDateTime startingDate = flight.getSegments().getFirst().getDepartureDate();
        return startingDate.isBefore(dateBefore);
    }
}
