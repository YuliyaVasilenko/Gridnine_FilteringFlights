package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatExceptionOfType;

class LongGroundTimeFilterTest {

    private Flight createFlightWithGroundTime(long groundTime) {
        LocalDateTime departureDate1 = LocalDateTime.of(2026, 8, 13, 15, 0);
        LocalDateTime arrivalDate1 = departureDate1.plusHours(2);
        LocalDateTime departureDate2 = arrivalDate1.plusHours(groundTime);
        LocalDateTime arrivalDate2 = departureDate2.plusHours(1);

        Segment s1 = new Segment(departureDate1, arrivalDate1);
        Segment s2 = new Segment(departureDate2, arrivalDate2);

        return new Flight(List.of(s1, s2));
    }

    @Test
    void constructorShouldThrowWhenMaxGroundTimeIsNegative() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new LongGroundTimeFilter(Duration.ofHours(-1)))
                .withMessageContaining("maxGroundTime must be non-negative");
    }

    @Test
    void exclude_SingleSegment_ShouldReturnFalse() {
        LocalDateTime departureDate = LocalDateTime.now();
        Segment segment = new Segment(departureDate, departureDate.plusHours(1));
        Flight flight = new Flight(List.of(segment));
        LongGroundTimeFilter filterSmall = new LongGroundTimeFilter(Duration.ofHours(2));
        LongGroundTimeFilter filterBig = new LongGroundTimeFilter(Duration.ofHours(5));

        assertThat(filterSmall.exclude(flight)).isFalse();
        assertThat(filterBig.exclude(flight)).isFalse();
    }

    @Test
    void exclude_TotalGroundTimeExceedsThreshold_ShouldReturnTrue() {
        Flight flight = createFlightWithGroundTime(3);
        LongGroundTimeFilter filterSmall = new LongGroundTimeFilter(Duration.ofHours(2));

        assertThat(filterSmall.exclude(flight)).isTrue();
    }

    @Test
    void exclude_GroundTimeIsWithinThreshold_ShouldReturnFalse() {
        Flight flight = createFlightWithGroundTime(4);
        LongGroundTimeFilter filterBig = new LongGroundTimeFilter(Duration.ofHours(5));

        assertThat(filterBig.exclude(flight)).isFalse();
    }

    @Test
    void exclude_NegativeGroundTime_ShouldReturnFalse() {
        LocalDateTime departureDate = LocalDateTime.of(2026, 8, 13, 16, 0);
        Segment segment1 = new Segment(departureDate, departureDate.plusHours(3));
        Segment segment2 = new Segment(departureDate.plusHours(1), departureDate.plusHours(5));
        Flight flight = new Flight(List.of(segment1, segment2));
        LongGroundTimeFilter filterSmall = new LongGroundTimeFilter(Duration.ofHours(1));
        LongGroundTimeFilter filterBig = new LongGroundTimeFilter(Duration.ofHours(5));

        assertThat(filterSmall.exclude(flight)).isTrue();
        assertThat(filterBig.exclude(flight)).isTrue();
    }
}