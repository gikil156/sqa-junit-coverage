package com.sqa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArrayCalculatorTest {

    private final ArrayCalculator calculator = new ArrayCalculator();

    // --- Giai quyet Issue #1: Bao phu 100% cau lenh (Statement Coverage) ---

    @Test
    void testSumPositive_NullArray() {
        // Chay qua Lenh 1 (True) va Lenh 2
        assertEquals(0, calculator.sumPositive(null));
    }

    @Test
    void testSumPositive_SinglePositiveElement() {
        // Chay qua Lenh 1 (False) -> Lenh 3 -> Lenh 4 -> Lenh 5 (True) -> Lenh 6 -> Lenh 7
        assertEquals(5, calculator.sumPositive(new int[]{5}));
    }
}