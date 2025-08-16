package com.mycompany.extraworksheet;

public class W8_Q2 {

    private String name;
    private int stdno;
    private int grade;

    public W8_Q2() {
    }
    public W8_Q2(String name,int stdno,int grade){
    this.name=name;
    this.grade=grade;
    this.stdno=stdno;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public void setStdno(int stdno) {
        this.stdno = stdno;
    }

    public void setGrade(int grade) {
        if (grade <= 40) {
            this.grade = 40;
        } else {
            this.grade = grade;
        }
    }

    public String getName() {
        return name;
    }

    public int getStdno() {
        return stdno;
    }

    public int getGrade() {
        return grade;
    }

    public char classifyGrade() {
        int num = grade / 10;
        switch (num) {
            case 10:
            case 9:
            case 8:
                return 'A';
            case 7:
            case 6:
            case 5:
                return 'B';
            default:
                return 'F';
        }
    }

    public void print() {
        System.out.println("the name is " + getName());
        System.out.println("the student nomber is " + getStdno());
        System.out.println("the grade is " + classifyGrade());
    }

}
