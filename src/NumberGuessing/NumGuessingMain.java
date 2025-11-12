package NumberGuessing;

import java.util.Random;
import java.util.Scanner;

public class NumGuessingMain {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts=0;
        int randomNumber= random.nextInt(1,11);

        System.out.println("Gussing game");
        System.out.print("guess a number between 1-10 : ");

        do{
            System.out.println("enter guess");
            guess = scanner.nextInt();
            attempts++;

            if(guess<randomNumber){
                System.out.println("too low.try again");
            }
            else if(guess>randomNumber){
                System.out.println("too high.try again");
            }
            else{
                System.out.println("correct. the number is "+randomNumber);
                System.out.println("attempts :  "+attempts);
            }

        }while(guess !=randomNumber);

    }
}
