package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double celsius = input.nextDouble();

        System.out.println(celsius * 9 / 5 + 32);
    }
}
