package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double kilometers = input.nextDouble();

        System.out.println(kilometers * 0.621371);
    }
}
