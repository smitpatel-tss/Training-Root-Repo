package com.tss.test;

import java.util.Scanner;

public class WaterBillCalculator {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the no. of units consumed : ");
        int n=sc.nextInt();
        int charge=0;
        int meter_charge=75;

        if(n>0){
            if (n <= 100) {

                charge=n*5;
            }
            else{
                if(n<=250){
                    charge=n*10;
                }
                else{
                    charge=n*20;
                }
            }
            int total_water_bill=charge+meter_charge;

            System.out.println("your water bill is : "+total_water_bill);
        }
        else{
            System.out.println("Enter Valid Value!!!");
        }

    }
}
