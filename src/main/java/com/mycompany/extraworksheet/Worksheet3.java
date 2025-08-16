package com.mycompany.extraworksheet;

import javax.swing.JOptionPane;
import java.util.Scanner;

public class Worksheet3 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter mark");
        //Q1
        int m = s.nextInt();
        if (m >= 50) {
            System.out.println("pass");
        } else {
            System.out.println("fail");
        }

        //Q2
        String str = JOptionPane.showInputDialog(null, "enter a number");
        int n = Integer.parseInt(str);
        if (n > 0 && n % 2 == 0) {
            JOptionPane.showMessageDialog(null, "the number is psitive and even");
        } else if (n > 0 && n % 2 == 1) {
            JOptionPane.showMessageDialog(null, "the number is psitive and odd");
        }

        if (n < 0 && n % 2 == 0) {
            JOptionPane.showMessageDialog(null, "the number is negative and even");
        } else if (n < 0 && n % 2 == -1) {
            JOptionPane.showMessageDialog(null, "the number is negative and odd");
        } else {
            JOptionPane.showMessageDialog(null, "the number is zero");
        }
        

        //Q3
        System.out.println("enter integer number");
        int n1 = s.nextInt();
        if (n1 % 5 == 0 && n1 % 6 == 0) {
            System.out.println("the number divisble by 5 and 6");
        } else if (n1 % 5 == 0 || n1 % 6 == 0) {
            System.out.println("the number divisble by 5 or 6");
        } else if (n1 % 5 == 0 ^ n1 % 6 == 0) {
            System.out.println("the number divisble by 5 or 6 but not both");
        }

        //Q4
        String j = JOptionPane.showInputDialog(null, "enter a number");
        double sal = Double.parseDouble(str);
        if (sal >= 1000) {
            double t = 0.18;
            double net_salary = sal - sal * t;
            JOptionPane.showMessageDialog(null,"net_salary "+net_salary, "net_salary ",JOptionPane.PLAIN_MESSAGE);
        } else if (sal >= 500 && sal < 1000) {
            double t = 0.12;
            double net_salary = sal - sal * t;
            JOptionPane.showMessageDialog(null,"net_salary "+net_salary, "net_salary ",JOptionPane.PLAIN_MESSAGE );
        } else {
            double t = 0.08;
            double net_salary = sal - sal * t;
            JOptionPane.showMessageDialog(null,"net_salary "+net_salary, "net_salary ",JOptionPane.PLAIN_MESSAGE);
        }
         

        //Q5
        String l = JOptionPane.showInputDialog(null, "enter a num 1");
        int num1 = Integer.parseInt(l);
        l = JOptionPane.showInputDialog(null, "enter a num 2");
        int num2 = Integer.parseInt(l);
        l = JOptionPane.showInputDialog(null, "enter an operator");
        char op = l.charAt(0);

        switch (op) {
            case '+':
                JOptionPane.showMessageDialog(null, "the add for num1+num2= " + (num1 + num2));
                break;
            case '-':
                JOptionPane.showMessageDialog(null, "the sub for num1-num2= " + (num1 - num2));
                break;
            case '*':
                JOptionPane.showMessageDialog(null, "the mul for num1*num2= " + (num1 * num2));
                break;
            case '/':
                JOptionPane.showMessageDialog(null, "the div for num1/num2= " + (num1 / num2));
                break;
            default:
                JOptionPane.showMessageDialog(null, "the operation is wrong");
        }

        // Q6
        int x = 0, a = 3;
        switch (a) {
            case 1:
                x += 5;
                break;
            case 2:
                x += 10;
                break;
            case 3:
                x += 16;
                break;
            case 4:
                x += 34;
                break;
        }
        System.out.println(x);
    }
}
