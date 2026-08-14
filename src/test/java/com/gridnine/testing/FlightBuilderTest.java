package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

class FlightBuilderTest extends FlightBuilder {

    @Test
    void createFlights_ShouldReturnNonEmptyList() {
        List<Flight> flights = FlightBuilder.createFlights();

        assertThat(flights).isNotEmpty();
        assertThat(flights.stream().map(Flight::getSegments).flatMap(List::stream).toList())
                .isNotEmpty();
    }
}