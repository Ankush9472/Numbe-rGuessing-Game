import java.util.Random;
import java.util.Scanner;

public class number_Guessing_Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.println("🎯 Welcome to the Number Guessing Game!");
        System.out.println("Rules:");
        System.out.println("1. The computer has chosen a number between 1 and 100.");
        System.out.println("2. You need to guess the number within limited chances based on difficulty level.");
        System.out.println();

        System.out.println("Select difficulty level:");
        System.out.println("1. Easy (10 chances)");
        System.out.println("2. Medium (5 chances)");
        System.out.println("3. Hard (3 chances)");

        int choice = sc.nextInt();
        int chances;

        if(choice==1)
        {
            chances=10;
        }
        else if(choice==2)
        {
            chances=5;
        }
        else {
            chances=3;
        }

        int secretNumber=random.nextInt(100)+1;

        boolean isGuessed=false;

        for(int i=0; i<chances; i++)
        {
            System.out.println("Attempt " + i +" of " +chances +"- Enter your guess ");
            int userGuess=sc.nextInt();

            if(userGuess==secretNumber)
            {
                System.out.println("Congratulations! You guessed the number in " + i + " attempts!");

                isGuessed=true;
                break;
            }
            else if(secretNumber<userGuess)
            {
                System.out.println("Incorrect! The number is less than " + userGuess);
            }

            else if(secretNumber>userGuess)
            {
                System.out.println("Incorrect! The number is Greater than " + userGuess);
            }
            else{
                System.out.println("You guessed the wrong number");
            }
        }
        System.out.println("The secret number is " + secretNumber);

        System.out.println("Thanks for playing");

        sc.close();


    }
}

