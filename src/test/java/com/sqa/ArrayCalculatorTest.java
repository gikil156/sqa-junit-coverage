package com.sqa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArrayCalculatorTest {

    private final ArrayCalculator calculator = new ArrayCalculator();

    // --- Giai quyet Issue #1: Bao phu 100% cau lenh (Statement Coverage) ---

    @Test
    void testSumPositive_NullArray() {
        // Duong di P1: Lenh 1 (True) -> Lenh 2
        assertEquals(0, calculator.sumPositive(null));
    }

    @Test
    void testSumPositive_SinglePositiveElement() {
        // Duong di P3: Lap 1 lan, nhanh if (num > 0) True
        assertEquals(5, calculator.sumPositive(new int[]{5}));
    }

    // --- Giai quyet Issue #2: Bao phu duong di (Path Coverage) ---

    @Test
    void testSumPositive_EmptyArray() {
        // Duong di P2: Vong lap for chay 0 lan
        assertEquals(0, calculator.sumPositive(new int[]{}));
    }

    @Test
    void testSumPositive_SingleNonPositiveElement() {
        // Duong di P4: Lap 1 lan, nhanh if (num > 0) False
        assertEquals(0, calculator.sumPositive(new int[]{-3}));
    }

    @Test
    void testSumPositive_MultipleMixedElements() {
        // Duong di P5: Lap nhieu lan, ket hop ca nhanh True, False va gia tri bien 0
        assertEquals(10, calculator.sumPositive(new int[]{4, -2, 0, 6}));
    }
}