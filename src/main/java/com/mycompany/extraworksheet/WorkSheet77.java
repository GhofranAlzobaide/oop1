
package com.mycompany.extraworksheet;
import java.util.Scanner;
public class WorkSheet77 {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int row=s.nextInt();
        int col=s.nextInt();
        int ascii[][]=new int[row][col];
        fillascii(ascii);
        fillLeteer(ascii);    
    }
    static void fillascii(int ar[][]){
    for(int i=0;i<ar.length;i++)
        for(int j=0;j<ar[i].length;j++)
            ar[i][j]=(int)(Math.random()*36)+65;
    }
    static void fillLeteer(int ar[][]){
    char arr[][]=new char[ar.length][ar[0].length];
    for(int i=0;i<ar.length;i++)
        for(int j=0;j<ar[i].length;j++){
           arr[i][j]=(char)(ar[i][j]);
            System.out.println(ar[i][j]+" "+arr[i][j]);
        }
    }
}

