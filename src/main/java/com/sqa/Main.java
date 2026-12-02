package com.sqa;

public class Main {
    public static void main(String[] args) {
        ArrayCalculator calculator = new ArrayCalculator();
        int[] sample = {4, -2, 0, 6};
        int result = calculator.sumPositive(sample);
        System.out.println("Tong cac so duong trong mang la: " + result);
    }
}