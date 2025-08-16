package com.mycompany.extraworksheet;
//INFORMATION_MESSAGE معلومه
//WARNING_MESSAGE تحذير
//ERROR_MESSAGE خطا
//PLAIN_MESSAGE من غير ايقونة

import javax.swing.JOptionPane;
import java.util.Scanner;

public class Worksheet4 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        /*System.out.print("enter a letter");
        String input = scanner.nextLine();

        if (input.length() == 1 && Character.isLetter(input.charAt(0))) {
            char ch = input.charAt(0);

            ch = Character.toLowerCase(ch);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("the letter is vaule");
            } else {
                System.out.println("the letter is consonant");
            }
        } else {
            System.out.println("please enter a letter");
        }
         */

 /* 
       String str=s.next();
       int sum=0;
       for(int i=0;i<str.length();i++){
          char ch=str.charAt(i);
          int num=Character.getNumericValue(ch);
          sum+=num;
       }
        System.out.println(sum);
        
         */
        //q4
        int n = s.nextInt(), sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i * i * i;
        }
        System.out.println(sum);
        //q5
        int num = s.nextInt();
        int x=1;
        for (int i = 1; i <= num; i++) {
        x*=i;
        }
        System.out.println(x);
        //q6 a)
        int n1=s.nextInt(),count=0;
        for(int i=1;i<=n1;i++){
        if(n1%i==0)
            count++;
        }
        if(count==2)
            System.out.println("prime");
        else
            System.out.println("not prime");
        // b)
        int n2 = s.nextInt(), cont = 0;
        while (n2 != -1 && n2!=0) {
            for (int i = 1; i <= n2; i++) {
                if (n2 % i == 0) {
                    cont++;
                }
            }
            if (cont == 2) {
                System.out.println("prime");
            } else {
                System.out.println("not prime");
            }
        }
        //q7
        double mark = s.nextDouble();
        double sum1 = 0, conte = 0;
            while (mark >= 0) {
                sum1 += mark;
                conte++;
                mark = s.nextDouble();
            }
        System.out.println(sum1 / conte);
        //q8
        for (int i = 1; i <= 4; i++) {
            for (int j = 4; j >= i; j--) {
                System.out.print("*");
            }
            System.out.println("");
        }

    }
}
