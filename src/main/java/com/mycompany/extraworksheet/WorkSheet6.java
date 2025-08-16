package com.mycompany.extraworksheet;

import java.util.Scanner;

public class WorkSheet6 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter the size");
        int size = s.nextInt();
        double ar[] = new double[size];
        double sum = 0;
        for (int i = 0; i < ar.length; i++) {
            System.out.println("enter the mark");
            ar[i] = s.nextDouble();
            System.out.println(ar[i]);
            sum += ar[i];

        }
        double avg = sum / ar.length;

        System.out.println("the avg is "+avg);
        int c = 0;
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] > avg) {
                c++;
            }
        }
        System.out.println("the marks which is above the avg is "+c);
        System.out.println("the min mark is "+minmark(ar));
        System.out.println("the max mark is "+maxmark(ar));
    }

    static double minmark(double[] ar) {
        double min = ar[0];
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] < min) {
                min = ar[i];
            }
        }
        return min;
    }

    static double maxmark(double[] ar) {
        double max = ar[0];
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] > max) {
                max = ar[i];
            }
        }
        return max;
    }
}
