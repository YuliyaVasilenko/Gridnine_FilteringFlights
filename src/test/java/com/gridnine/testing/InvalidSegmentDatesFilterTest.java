package com.gridnine.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class InvalidSegmentDatesFilterTest {
    private InvalidSegmentDatesFilter filter;
    private Segment validSegment;
    private Segment invalidSegment;

    @BeforeEach
    void setUp() {
        filter = new InvalidSegmentDatesFilter();

        LocalDateTime departureDate = LocalDateTime.now();
        validSegment = new Segment(departureDate, departureDate.plusHours(2));
        invalidSegment = new Segment(departureDate, departureDate.minusHours(1));
    }

    @Test
    void exclude_SegmentHasArrivalBeforeDeparture_ShouldReturnTrue() {
        Flight flight = new Flight(List.of(invalidSegment));

        assertThat(filter.exclude(flight)).isTrue();
    }

    @Test
    void exclude_AllSegmentsAreValid_ShouldReturnFalse() {
        Flight flight = new Flight(List.of(validSegment));

        assertThat(filter.exclude(flight)).isFalse();
    }

    @Test
    void exclude_MultiSegmentFlightWithOneInvalidSegment_ShouldReturnTrue() {
        Flight flight = new Flight(List.of(validSegment, invalidSegment));

        assertThat(filter.exclude(flight)).isTrue();
    }
}