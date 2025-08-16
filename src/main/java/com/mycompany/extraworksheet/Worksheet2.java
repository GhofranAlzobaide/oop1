

package com.mycompany.extraworksheet;

import javax.swing.JOptionPane;
import java.util.Scanner;

public class Worksheet2 {

    public static void main(String[] args) {
      //Q1
    Scanner s=new Scanner(System.in);
    System.out.println("enter mark1");
    int m1=s.nextInt();
    System.out.println("enter mark2");
    int m2=s.nextInt();
    System.out.println("enter mark3");
    int m3=s.nextInt();
    System.out.println("the avarge of three marks is: ");
    System.out.println((m1+m2+m3)/3);
    
      //Q2
    System.out.println("enrter a character");
    String l=s.next();
    int ch=l.charAt(0);
    System.out.println("the ascii code of the character is: "+ch);

      //Q3
    String j=JOptionPane.showInputDialog(null,"Enter the fahrenheit degree: ");
    double f=Double.parseDouble(j);
    double c=(5.0/9)*(f-32);
    System.out.println("The degree in celsius is: "+c);
    
      //Q4
    String e=JOptionPane.showInputDialog(null,"Enter tha radius of the circle: ");
    double r=Double.parseDouble(e);
    double area=Math.PI*Math.pow(r,2);
    System.out.println("the area of circle is : "+area);
      //Q4 using console
    double i=s.nextDouble();
     double area2=Math.PI*Math.pow(i,2);
        System.out.println("the area of circle is : "+area2); 
        
        
    }
}
