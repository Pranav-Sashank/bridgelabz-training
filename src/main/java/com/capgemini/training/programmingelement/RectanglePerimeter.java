package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class RectanglePerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double length = input.nextDouble();
        double width = input.nextDouble();

        System.out.println(2 * (length + width));
    }
}
