package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class AverageOfThreeNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double firstNumber = input.nextDouble();
        double secondNumber = input.nextDouble();
        double thirdNumber = input.nextDouble();

        System.out.println((firstNumber + secondNumber + thirdNumber) / 3);
    }
}
