package com.gridnine.testing;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author YuliyaVasilenko
 * @version 1.0.0
 * <p>Date 13.08.2026</p>
 * A class for a testing run for all filters
 */
public class Main {
    public static void main(String[] args) {
        List<Flight> flights = FlightBuilder.createFlights();
        FlightValidationUtil flightValidationUtil = new FlightValidationUtil();

        if (!flightValidationUtil.hasInvalidData(flights)) {
            FlightPrinter flightPrinter = new ConsoleFlightPrinter();

            applyAndPrint(flights, flightPrinter, "Departed before current moment",
                    new DepartedBeforeDateFilter(LocalDateTime.now()));

            applyAndPrint(flights, flightPrinter, "Invalid segment dates (arrival before departure)",
                    new InvalidSegmentDatesFilter());

            applyAndPrint(flights, flightPrinter, "Total ground time exceeds 2 hours",
                    new LongGroundTimeFilter(Duration.ofHours(2)));
        }
    }

    private static void applyAndPrint(List<Flight> allFlights,
                                      FlightPrinter printer,
                                      String filterName,
                                      FlightFilter filter) {
        List<Flight> notExcluded = allFlights.stream()
                .filter(flight -> !filter.exclude(flight))
                .toList();

        printer.printNotExcludedFlights(filterName, notExcluded);
    }
}