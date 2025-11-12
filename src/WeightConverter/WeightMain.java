package WeightConverter;

import java.util.Scanner;

public class WeightMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("weight conversion program ");
        System.out.println("1: convert lbs to kgs");
        System.out.println("2: convert kgs to lbs");

        System.out.print("choose an option : ");
        choice = scanner.nextInt();

        if(choice==1){
            System.out.println("enter the weight in lbs");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453;
            System.out.printf("the new weight in kgs is : %.2f ",newWeight);
        }
        else if(choice==2){
            System.out.println("enter the weight in kgs");
            weight = scanner.nextDouble();
            newWeight = weight * 2.2046;
            System.out.printf("the new weight in kgs is : %.2f ",newWeight);
        }
        else{
            System.out.println("that was a not a valid choice");
        }
        scanner.close();
    }
}

