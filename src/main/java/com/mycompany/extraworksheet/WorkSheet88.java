
package com.mycompany.extraworksheet;

public class WorkSheet88 {

    public static void main(String[] args) {
       W8_Q3 a1=new W8_Q3();
       W8_Q3 a2=new W8_Q3();
       a1.setBalance(1000);
       a2.setBalance(2000);
        System.out.println(a1.getBalance());
        System.out.println(a2.getBalance());
        a1.withDraw(100);
        a1.deposit(50);
        System.out.println("the balance of a1 "+a1.getBalance());
        System.out.println("the balance of a2"+a2.getBalance());
        System.out.println(W8_Q3.getnum());
    }
}
