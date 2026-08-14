package com.gridnine.testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatExceptionOfType;

class DepartedBeforeDateFilterTest {
    private DepartedBeforeDateFilter filter;
    private LocalDateTime dateThreshold;

    @BeforeEach
    void setUp() {
        dateThreshold = LocalDateTime.of(2026, 8, 13, 15, 0);
        filter = new DepartedBeforeDateFilter(dateThreshold);
    }

    @Test
    void constructor_NullDateBefore_ShouldThrowNullPointerException() {
        assertThatExceptionOfType(NullPointerException.class)
                .isThrownBy(() -> new DepartedBeforeDateFilter(null))
                .withMessageContaining("dateBefore must not be null");
    }

    @Test
    void exclude_FirstSegmentDepartsBeforeThreshold_ShouldReturnTrue() {
        Segment segment = new Segment(dateThreshold.minusDays(1), dateThreshold.minusHours(10));
        Flight flight = new Flight(List.of(segment));

        assertThat(filter.exclude(flight)).isTrue();
    }

    @Test
    void exclude_FirstSegmentDepartsAfterThreshold_ShouldReturnFalse() {
        Segment segment = new Segment(dateThreshold.plusDays(1), dateThreshold.plusDays(2));
        Flight flight = new Flight(List.of(segment));

        assertThat(filter.exclude(flight)).isFalse();
    }
}