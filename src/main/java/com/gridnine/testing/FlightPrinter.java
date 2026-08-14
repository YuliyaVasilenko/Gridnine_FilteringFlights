package com.gridnine.testing;

import java.util.List;

/**
 * @author YuliyaVasilenko
 * @version 1.0.0
 * <p>Date 13.08.2026</p>
 * Contract for outputting information about not excluded flights by filtering rules.
 */
public interface FlightPrinter {

    /**
     * Outputs information about all flights that are not excluded by one filtering rule.
     *
     * @param ruleName the name of the filtering rule
     * @param flights  the list of flights not excluded by the filter
     */
    void printNotExcludedFlights(String ruleName, List<Flight> flights);
}
