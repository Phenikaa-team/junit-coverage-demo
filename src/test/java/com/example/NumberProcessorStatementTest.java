package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Statement coverage tests for {@link NumberProcessor#sumPositiveEvens(int[])}.
 * Covers every executable statement in the method with minimal test cases.
 */
class NumberProcessorStatementTest {

    @Test
    void testNullInputCoversGuardReturn() {
        assertEquals(-1, NumberProcessor.sumPositiveEvens(null));
    }

    @Test
    void testMixedArrayCoversLoopAndBranchStatements() {
        assertEquals(2, NumberProcessor.sumPositiveEvens(new int[]{2, 3}));
    }
}
