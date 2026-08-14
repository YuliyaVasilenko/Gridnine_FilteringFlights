package com.gridnine.testing;

import java.util.List;
import java.util.Objects;

/**
 * @author YuliyaVasilenko
 * @version 1.0.0
 * <p>Date 14.08.2026</p>
 * Basic structural validator for flight data.
 */
public class FlightValidationUtil {

    /**
     * Checks whether the provided list of flights contains any structurally invalid data.
     * Does not check business rules (as arrival vs departure date and time).
     *
     * @param flights the list of flights to validate
     * @return {@code true} if the list is {@code null}, contains any {@code null} flight
     * or any flight contains any {@code null} segment; {@code false} otherwise
     */
    public boolean hasInvalidData(List<Flight> flights) {
        if (flights == null) {
            return true;
        }

        boolean hasNullFlight = flights.stream()
                .anyMatch(Objects::isNull);

        if (hasNullFlight) {
            return true;
        }

        return flights.stream()
                .flatMap(flight -> flight.getSegments().stream())
                .anyMatch(Objects::isNull);
    }
}
