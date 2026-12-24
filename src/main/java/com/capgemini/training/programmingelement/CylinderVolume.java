package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class CylinderVolume {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double radius = input.nextDouble();
        double height = input.nextDouble();

        System.out.println(Math.PI * radius * radius * height);
    }
}
