package com.mycompany.extraworksheet;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class Worksheet5 {

    public static char getGrade(double mark) {
        switch ((int) mark / 10) {
            case 10:
            case 9:
                return 'A';
            case 8:
                return 'B';
            case 7:
                return 'C';
            case 6:
                return 'D';
            case 5:
                return 'E';
            default:
                return 'F';
        }

    }

    public static double calAvg(double sum, int num) {
        double avg = sum / num;
        return avg;
    }

    public static String getR(double avg) {
        if (avg >= 50) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public static void printR(double avg) {
        if (getR(avg) == "Pase") {
            System.out.println("congrat...");
        } else {
            System.out.println("Sorry...");
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int count = 0;
        double sum = 0;
        System.out.println("enter a mark ");
        double mark = s.nextDouble();
        while (mark >= 0) {
            System.out.println(getGrade(mark));
            System.out.println("enter a mark ");
            sum = +mark;
            count++;
            mark = s.nextDouble();
        }
        double avg = calAvg(sum, count);
        System.out.println("the avg is= " + avg);
        System.out.println(getR(avg));
        printR(avg);
//INFORMATION_MESSAGE
//ERROR_MESSAGE
//WARNING_MESSAGE
//PLAIN_MESSAGE
        ////////////////////////
JOptionPane.showMessageDialog(null, "ghofran", "hellow", JOptionPane.PLAIN_MESSAGE);
    }
}
