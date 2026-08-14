package com.gridnine.testing;

/**
 * @author YuliyaVasilenko
 * @version 1.0.0
 * <p>Date 13.08.2026</p>
 * Functional interface representing a filtering strategy for flights.
 * Define a rule for excluding flights. Can be used for streams/lambdas.
 */
@FunctionalInterface
public interface FlightFilter {

    /**
     * Determines whether the given flight should be excluded by this filter.
     *
     * @param flight the flight to evaluate
     * @return {@code true} if the flight should be excluded, {@code false} otherwise
     */
    boolean exclude(Flight flight);
}
