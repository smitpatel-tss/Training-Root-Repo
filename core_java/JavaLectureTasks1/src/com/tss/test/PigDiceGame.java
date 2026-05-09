package com.tss.test;
import java.util.Random;
import java.util.Scanner;

public class PigDiceGame {
    static Scanner scanner=new Scanner(System.in);
    static Random random = new Random();

//    https://teams.microsoft.com/l/message/19:meeting_NGIzYjI2ODAtMzBhZC00MDY5LWI4MzYtZjJkYmU5OTNiOWVk@thread.v2/1768463355666?context=%7B%22contextType%22%3A%22chat%22%7D
//    https://youtu.be/QGJrmQ8ORbI
    public static void main(String[] args) {
        int totalScore=0;

        for(int i=1;i<=5;i++){
            System.out.println("------TURN "+i+"------");

            totalScore+=turnCalculation(totalScore);

            if(totalScore>=20){
                System.out.println("You Won in "+i+" Turns!!!\nYour Total Score: "+totalScore);
                return;
            }
        }
        System.out.println("Game Over!\n Your 5 turns are over\nYour Total Score: "+totalScore);

    }

    private static int turnCalculation(int score){
        int currentScore=0;
        while(true){

            if((score+currentScore)>=20){
                return currentScore;
            }

            System.out.println("Roll or Hold?(r/h)");
            String r_or_h=scanner.next();

            if (!(r_or_h.equalsIgnoreCase("r") || r_or_h.equalsIgnoreCase("h"))) {
                System.out.println("Enter Valid value!!!");
                continue;
            }


            if(r_or_h.equalsIgnoreCase("r")){
                int die = random.nextInt(1,7);
                System.out.println("Die: "+die);
                if(die==1){
                    System.out.println("Turn End!");
                    return 0;
                }
                currentScore+=die;
            } else{
                System.out.println("Your Current Score: "+(currentScore+score));
                return currentScore;
            }
        }
    }
}
