package BankingProgram;

import java.util.Scanner;

public class BankMain {

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

       double balance=0;
       boolean isRunning = true;
       int choice;


       while(isRunning){
           System.out.println("*************");
           System.out.println("banking program");
           System.out.println("*************");
           System.out.println("1. show balance");
           System.out.println("2. deposite");
           System.out.println("3. withdraw");
           System.out.println("4. exit");
           System.out.println("*************");

           System.out.print("Enter your choice (1-4) : ");
           choice = scanner.nextInt();

           switch(choice){
               case 1: showBalance(balance);
               case 2: balance=balance+deposite();
               case 3: balance=balance- withdraw(balance);
               case 4:isRunning = false;
               default: System.out.println("invalid choice");
           }
       }
        System.out.println("*************");
        System.out.println("thank you have a nice day");
        System.out.println("*************");

        scanner.close();
    }
    static void showBalance(double balance){
        System.out.println("*************");
        System.out.println("$%.2f"+balance);
    }

    static double deposite(){
        double amount;
        System.out.println("enter an amount to be deposited : ");
        amount=scanner.nextDouble();

        if(amount<0){
            System.out.println("invalid amount");
            return 0;
        }else{
            return amount;
        }
    }
    static double withdraw(double balance){
        double amount;
        System.out.println("enter an amount to be withdrawn : ");
        amount=scanner.nextDouble();
        if(amount>balance){
            System.out.println("Insufficient funds");
            return 0;
        }else if(amount<0){
            System.out.println("invalid amount");
            return 0;
        }else {
            return amount;
        }
    }

}
