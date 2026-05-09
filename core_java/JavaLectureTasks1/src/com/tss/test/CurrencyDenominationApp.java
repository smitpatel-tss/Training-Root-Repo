package com.tss.test;

import java.util.Scanner;

public class CurrencyDenominationApp {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        System.out.println("Enter your amount: ");
        int amount=scanner.nextInt();

        if(amount<=0){
            System.out.println("Enter valid value!");
            return;
        }

        if(amount>50000 || amount %100 !=0){
            System.out.println("Give amount in multiple of 100 and less than 50000");
            return;
        }
        int temp=amount;
        int twoThousand=0;
        int fiveHundred=0;
        int twoHundred=0;
        int hundred=0;

            if(temp>=2000){
                twoThousand=temp/2000;
                temp=temp-(twoThousand*2000);
            }
            if(temp>=500){
                fiveHundred=temp/500;
                temp=temp-(fiveHundred*500);
            }

            if(temp>=200){
                twoHundred=temp/200;
                temp=temp-(twoHundred*200);
            }

            if(temp>=100){
                hundred=temp/100;
                temp=temp-(hundred*100);
            }


        if(twoThousand!=0){
            System.out.println("Two Thousand :"+twoThousand);
        }
        if(fiveHundred!=0){
            System.out.println("Five Hundred :"+fiveHundred);
        }
        if(twoHundred!=0){
            System.out.println("Two Hundred :"+twoHundred);
        }
        if(hundred!=0){
            System.out.println("Hundred :"+hundred);
        }
    }
}
