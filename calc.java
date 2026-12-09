package com.example.myapp1;

import java.util.Scanner;

public class Main{
    static void plus(int number,int number2,int total){
        total = number + number2;
        System.out.println("total:" + total);
    }
    static void multiply(int num1,int num2,int product){
        product = num1*num2;
        System.out.println("product:" + product );
    }
    public static void main(String[]args){
        Scanner hi = new Scanner(System.in);
        Boolean playing = true;
        String ifquit = "";
        int total = 0;
        int product =0;
        String whattypecalc = "Addition";
        if(ifquit.contains("MULTIPLY")){
            whattypecalc = "MULTIPLY";
        }
        if(whattypecalc.contains("Addition")){
            while(playing){
             System.out.println("enter num 1");
             System.out.print("\033[32m@\033[0m");
             int number = hi.nextInt();
             hi.nextLine();
             
             System.out.println("enter num 2");
             int number2 = hi.nextInt();
             hi.nextLine();
             plus(number,number2,total);
             
             System.out.println("press q to quit and any key to do this thing again or type multiply");
             ifquit = hi.nextLine().toUpperCase();
             
             
             if(ifquit.contains("Q")){
                 playing = false;
             }
             if (ifquit.contains("MULTIPLY")){
                 System.out.println("enter num1");
                 int num1 = hi.nextInt();
                 hi.nextLine();
                 System.out.println("enter num2");
                 int num2 = hi.nextInt();
                 hi.nextLine();
                 multiply(num1,num2,product);
                 System.out.println("press q to quit and any key to do this thing again or type Addition");
                 ifquit = hi.nextLine().toUpperCase();
                 if(ifquit.contains("Q")){
                 playing = false;
             }
             }
             
        }
        hi.close();
                 }
             }
             
             
         }
        
        
        
        
        
        
    
