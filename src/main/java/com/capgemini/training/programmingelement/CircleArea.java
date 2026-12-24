package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class CircleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double radius = input.nextDouble();

        System.out.println(Math.PI * radius * radius);
    }
}
