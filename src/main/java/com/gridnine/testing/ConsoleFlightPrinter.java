package com.gridnine.testing;

import java.util.List;

/**
 * @author YuliyaVasilenko
 * @version 1.0.0
 * <p>Date 13.08.2026</p>
 * Printing to the console an information about not excluded flights by filtering rules.
 */
public class ConsoleFlightPrinter implements FlightPrinter {
    @Override
    public void printNotExcludedFlights(String filterName, List<Flight> flights) {
        System.out.println("Filter: " + filterName);
        if (flights.isEmpty()) {
            System.out.println("No flights matches this filter.");
        } else {
            for (Flight flight : flights) {
                System.out.println(flight);
            }
        }
        System.out.println();
    }
}
