

package com.mycompany.extraworksheet;

public class Mavenproject1 {

    public static void main(String[] args) {
      //Q1
    System.out.println("welcome to java class");
    
      //Q2
    int x=10,y=50;
    System.out.println(x+" "+y);
    int z;
    z=x;x=y;y=z;
    System.out.println(x+" "+y);
    
       //Q3
    int x1=1,y1=1,a=1,b=1,c=1;
    System.out.println((3+4*x1)/5-(10*((y1-5)*(a+b+c)))/x1+9*((4/x1)+((9+x1)/y1)));
    
       //Q4
    int d=123,digt,sum=0;
    digt=d%10;
    sum+=digt;
    d/=10;
    digt=d%10;
    sum+=digt;
    d/=10;
    sum+=d;
        System.out.println(sum);
    
    
    }
}
