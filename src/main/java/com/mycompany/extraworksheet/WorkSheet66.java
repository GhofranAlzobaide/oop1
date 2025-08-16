package com.mycompany.extraworksheet;

import java.util.Scanner;

public class WorkSheet66 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter two num please");
        int num1 = s.nextInt();
        int num2 = s.nextInt();
        int temp=0;
        if (num1 > num2) {
            temp = num1;
            num1 = num2;
            num2 = temp;
        }
        char ch[] = new char[(num2 - num1) + 1];

        int numbers[] = new int[(num2 - num1) + 1];
        for (int i = 0; i < numbers.length; i++) {
                numbers[i] = num1+i;
        }
        
        System.out.println("enter a num from" + num1 + " -> " + num2);
        int num = s.nextInt();
        System.out.println(somOfGraters(numbers, num));
        fillEven(numbers, ch);
    }

    static int somOfGraters(int[] numbers, int num) {
        int sum = 0;
        boolean f = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == num) {
                f = true;
            }
            if (f) {
                sum += numbers[i];
            }
        }
        return sum;
    }

    static void fillEven(int[] numbers, char ch[]) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                ch[i] = 'E';
            } else {
                ch[i] = 'O';
            }
            System.out.println(ch[i]);
        }
    }
}
