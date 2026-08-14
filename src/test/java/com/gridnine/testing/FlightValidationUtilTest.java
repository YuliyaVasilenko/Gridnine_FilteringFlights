package com.gridnine.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class FlightValidationUtilTest {
    private FlightValidationUtil flightValidationUtil;

    @BeforeEach
    void setUp() {
        flightValidationUtil = new FlightValidationUtil();
    }

    @Test
    void hasInvalidData_NullList_ShouldReturnTrue() {
        assertThat(flightValidationUtil.hasInvalidData(null))
                .isTrue();
    }

    @Test
    void hasInvalidData_NullFlight_ShouldReturnTrue() {
        List<Segment> segments = List.of(new Segment(LocalDateTime.now(), LocalDateTime.now()));
        List<Flight> listWithNullFlight = new ArrayList<>();
        listWithNullFlight.add(new Flight(segments));
        listWithNullFlight.add(null);
        assertThat(flightValidationUtil.hasInvalidData(listWithNullFlight))
                .isTrue();
    }

    @Test
    void hasInvalidData_NullSegment_ShouldReturnTrue() {
        List<Segment> segments = new ArrayList<>();
        segments.add(new Segment(LocalDateTime.now(), LocalDateTime.now()));
        segments.add(null);
        List<Flight> listFlightWithNullSegment = List.of(new Flight(segments));
        assertThat(flightValidationUtil.hasInvalidData(listFlightWithNullSegment))
                .isTrue();
    }

    @Test
    void hasInvalidData_ValidData_ShouldReturnFalse() {
        List<Segment> segments = List.of(new Segment(LocalDateTime.now(), LocalDateTime.now()));
        List<Flight> listFlightWithNullSegment = List.of(new Flight(segments));
        assertThat(flightValidationUtil.hasInvalidData(listFlightWithNullSegment))
                .isFalse();
    }
}