package com.tss.test;
import java.util.Random;
import java.util.Scanner;

public class RandomNumberGuesser {
    public static void main(String[] args) {


        Random random = new Random();
        int number = random.nextInt(100)+1;
        System.out.println("System's Guessed Number: "+number);

        Scanner scanner= new Scanner(System.in);

        System.out.println("Enter your number: ");
        int userInput=scanner.nextInt();

        if(userInput <=0 || userInput>100){
            System.out.println("ENTER VALID NUMBER BETWEEN 1 TO 100");
        }
        int attempts=0;

        while(true){
            attempts++;
            if(attempts>=5){
                System.out.println("Game Over...!");
                System.out.println("Do you want to play again? (true/false) :");
                boolean flag=scanner.nextBoolean();

                if(flag){
                    number=random.nextInt(100)+1;
                    attempts=0;
                    System.out.println("System's Guessed Number: "+number);
                }
                else{
                    break;
                }
            }
            else if(userInput==number){
                System.out.println("Yeahhh You Wonn in "+attempts+" attempts");
                System.out.println("Do you want to play again? (true/false) :");
                boolean flag=scanner.nextBoolean();

                if(flag){
                    number=random.nextInt(100)+1;
                    attempts=0;
                    System.out.println("System's Guessed Number: "+number);
                }
                else{
                    break;
                }
            } else if (userInput>number) {
                System.out.println("SorryToo High");

                System.out.println("Enter your number: ");
                userInput=scanner.nextInt();

                if(userInput <=0 || userInput>100){
                    System.out.println("ENTER VALID NUMBER BETWEEN 1 TO 100");
                }

            }
            else{
                System.out.println("SorryToo Low");

                System.out.println("Enter your number: ");
                userInput=scanner.nextInt();

                if(userInput <=0 || userInput>100){
                    System.out.println("ENTER VALID NUMBER BETWEEN 1 TO 100");
                }

            }

        }


    }
}
