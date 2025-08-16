package com.mycompany.extraworksheet;

public class WorkSheet7 {

    public static void main(String[] args) {
        int ar[][] = {{1, 2, 3, 4}, {7, 8, 2, 2}, {9, 8, 7, 6}, {1, 0, 1, 2}};//4row
        System.out.println("the sum of ar " + getSum(ar));
        System.out.println("the sum of row3 " + getSumOfrow3(ar));
        System.out.println("the sum of col3 " + getSumOfcol3(ar));
        System.out.println("the sum of md " + getSumOfMD(ar));
        printRowsSum(ar);
        printcolsSum(ar);
    }

    static void printcolsSum(int ar[][]) {
        int sum = 0;
        for (int i = 0; i < ar[i].length; i++) {
            for (int j = 0; j < ar.length; j++) {
                sum += ar[j][i];
            }
            System.out.println("the sum of" + (i + 1) + "is " + sum);
            sum = 0;
        }
    }

    static void printRowsSum(int ar[][]) {
        int sum = 0;
        for (int i = 0; i < ar.length; i++) {
            for (int j = 0; j < ar[i].length; j++) {
                sum += ar[i][j];
            }
            System.out.println("the sum of" + (i + 1) + "is " + sum);
            sum = 0;
        }
    }

    static int getSumOfMD(int ar[][]) {
        int sum = 0;
        for (int i = 0; i < ar.length; i++) {
            for (int j = 0; j < ar[i].length; j++) {
                if (i == j) {
                    sum += ar[i][j];
                }
            }
        }
        return sum;
    }

    static int getSumOfcol3(int ar[][]) {
        int sum = 0;
        for (int i = 0; i < ar.length; i++) {
            sum += ar[i][2];
        }
        return sum;
    }

    static int getSumOfrow3(int ar[][]) {
        int sum = 0;
        for (int i = 0; i < ar[2].length; i++) {
            sum += ar[2][i];
        }
        return sum;
    }

    static int getSum(int ar[][]) {
        int sum = 0;
        for (int i = 0; i < ar.length; i++) {
            for (int j = 0; j < ar[i].length; j++) {
                sum += ar[i][j];
            }
        }
        return sum;
    }
}
