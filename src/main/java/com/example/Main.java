package com.example;


public class Main {
    public int add(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        Main m = new Main();
        int result = m.add(3, 4);
        System.out.println("Addition of 3+4=" + result);
        System.out.println("Execute Successfully");
    }
}