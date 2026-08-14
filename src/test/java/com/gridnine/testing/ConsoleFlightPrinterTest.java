package com.gridnine.testing;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ConsoleFlightPrinterTest {
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    private ConsoleFlightPrinter printer;

    private Flight flight1;
    private Flight flight2;
    private List<Flight> flights;
    private String filterName;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStream));

        printer = new ConsoleFlightPrinter();

        LocalDateTime now = LocalDateTime.now();
        Segment segment1 = new Segment(now, now.plusHours(1));
        Segment segment2 = new Segment(now.plusDays(1), now.plusDays(1).plusHours(1));

        flight1 = new Flight(List.of(segment1));
        flight2 = new Flight(List.of(segment2));
        flights = List.of(flight1, flight2);

        filterName = "TestFilter";
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    void printNotExcludedFlights_NoFlightsMatchesFilter_ShouldPrintCorrectMessage() {
        List<Flight> emptyList = Collections.emptyList();

        printer.printNotExcludedFlights(filterName, emptyList);

        String output = outputStream.toString();
        assertThat(output)
                .contains("Filter: " + filterName)
                .contains("No flights matches this filter.")
                .endsWith("\n");
    }

    @Test
    void printNotExcludedFlights_TwoFlightsMatchesFilter_ShouldPrintEachFlight() {
        printer.printNotExcludedFlights(filterName, flights);

        String output = outputStream.toString();
        assertThat(output)
                .startsWith("Filter: " + filterName)
                .contains(flight1.toString())
                .contains(flight2.toString())
                .doesNotContain("No flights matches this filter.");
    }

    @Test
    void printNotExcludedFlights_TwoFlightsMatchesFilter_ShouldSaveOrderOfFlights() {
        printer.printNotExcludedFlights(filterName, flights);

        String output = outputStream.toString();
        int index1 = output.indexOf(flight1.toString());
        int index2 = output.indexOf(flight2.toString());

        assertThat(index1).isLessThan(index2);
    }

    @Test
    void printNotExcludedFlights_TwoFlightsMatchesFilter_ShouldFormattedCorrectly() {
        printer.printNotExcludedFlights(filterName, flights);

        String output = outputStream.toString();
        String[] lines = output.split("\n");

        assertThat(lines).hasSize(4);
        assertThat((lines[0]).trim()).isEqualTo("Filter: " + filterName);
        assertThat((lines[1]).trim()).isEqualTo(flight1.toString());
        assertThat((lines[2]).trim()).isEqualTo(flight2.toString());
        assertThat((lines[3]).trim()).isEmpty();
    }
}