package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Path coverage tests for {@link NumberProcessor#sumPositiveEvens(int[])}.
 * Covers all feasible control-flow paths including guard conditions,
 * single-iteration loop outcomes, and multi-iteration mixed branches.
 */
class NumberProcessorPathTest {

    @Test
    void path1_nullArray() {
        assertEquals(-1, NumberProcessor.sumPositiveEvens(null));
    }

    @Test
    void path2_emptyArray() {
        assertEquals(-1, NumberProcessor.sumPositiveEvens(new int[]{}));
    }

    @Test
    void path3_singleNonPositiveElement() {
        assertEquals(0, NumberProcessor.sumPositiveEvens(new int[]{-2}));
    }

    @Test
    void path4_singlePositiveOddElement() {
        assertEquals(0, NumberProcessor.sumPositiveEvens(new int[]{3}));
    }

    @Test
    void path5_singlePositiveEvenElement() {
        assertEquals(4, NumberProcessor.sumPositiveEvens(new int[]{4}));
    }

    @Test
    void path6_multipleIterationsMixedElements() {
        assertEquals(10, NumberProcessor.sumPositiveEvens(new int[]{-2, 3, 4, 6}));
    }
}
