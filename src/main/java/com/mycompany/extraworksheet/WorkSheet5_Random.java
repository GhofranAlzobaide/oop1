package com.mycompany.extraworksheet;

import javax.swing.JOptionPane;

public class WorkSheet5_Random {

    public static int calRightAnswer(int n1, int n2) {
        int sum = n1 + n2;
        return sum;
    }

    public static boolean checkAnswer(int n1, int n2, int n3) {
        if (calRightAnswer(n1, n2) == n3) {
            return true;
        }
        return false;

    }

    public static void main(String[] args) {

        int r1 = (int) (Math.random() * 10 - 1 + 1) + 1;
        int r2 = (int) (Math.random() * 10 - 1 + 1) + 1;
        String str = JOptionPane.showInputDialog(null, "What is the result of " + r1 + "+" + r2 + "???!!!", "Guess??!!!", JOptionPane.QUESTION_MESSAGE);
        int num = Integer.parseInt(str);
        if (checkAnswer(r1, r2, num) == true) {
            JOptionPane.showMessageDialog(null, "Wow!!!Right!!!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Sorry!!!Wrong!!!", "Result", JOptionPane.ERROR_MESSAGE);
        }

    }
}
