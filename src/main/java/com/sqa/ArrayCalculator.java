package com.sqa;

public class ArrayCalculator {

    public int sumPositive(int[] numbers) {
        if (numbers == null) {          // Lệnh 1 (Rẽ nhánh 1)
            return 0;                   // Lệnh 2
        }

        int sum = 0;                    // Lệnh 3
        for (int num : numbers) {       // Lệnh 4 (Vòng lặp)
            if (num > 0) {              // Lệnh 5 (Rẽ nhánh 2)
                sum += num;             // Lệnh 6
            }
        }

        return sum;                     // Lệnh 7
    }
}