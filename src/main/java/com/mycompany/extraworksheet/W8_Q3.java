
package com.mycompany.extraworksheet;

public class W8_Q3 {
    private static int num;
    private int id;
    private double balance;
    
    public  W8_Q3() {
    num++;
    id=num;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    public static void setNum(int num){
        W8_Q3.num=num;
    }
    public static int getnum(){
        return num;
    }
    
    public void withDraw(double amount){
    if (amount>balance)
            System.out.println("the balance is not enough");
    else
             balance-=amount; 
    }
    
    public void deposit(double amount){
         balance+=amount;
    }
}
