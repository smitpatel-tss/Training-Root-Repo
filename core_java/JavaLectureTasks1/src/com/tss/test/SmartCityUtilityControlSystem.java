package com.tss.test;

import java.util.Scanner;

public class SmartCityUtilityControlSystem {
    static Scanner scanner= new Scanner(System.in);
    public static void main(String[] args) {

        while(true){

            System.out.println("::::::::::::WELCOME TO SMART CITY UTILITY CONTROL SYSTEM::::::::::::");
            System.out.println("Main Menu:");
            System.out.println("1. Electricity Service");
            System.out.println("2. Water Service");
            System.out.println("3. Internet Service");
            System.out.println("4. Exit");

            System.out.println("Enter your option from Menu:");
            int choice= scanner.nextInt();
            switch (choice){
                case 1:
                    electricityService();
                    break;
                case 2:
                    waterService();
                    break;
                case 3:
                    internetService();
                    break;
                case 4 :
                    scanner.close();
                    return;
                default:
                    System.out.println("Enter the valid input from 1 to 4");
            }
        }

    }

    private static void electricityService(){

        while(true){
            System.out.println("---------------ELECTRICITY SERVICE---------------");
            System.out.println("-> Submenu:");
            System.out.println("1. Domestic Connection");
            System.out.println("2. Commercial Connection");
            System.out.println("3. Industrial Connection");
            System.out.println("4. Back");

            System.out.println("Enter your option from Menu:");
            int choice= scanner.nextInt();

            switch (choice) {
                case 1:
                    domesticConnection();
                    break;

                case 2:
                    commercialConnection();
                    break;
                case 3:
                    industrialConnection();
                    break;
                case 4 :
                    return;
                default:
                    System.out.println("Enter the valid input from 1 to 4");
            }
        }

    }

    private static void industrialConnection(){
        System.out.println("Enter Unit Consumed :");
        int units = scanner.nextInt();
        float energy_charge = 0;
        int fixed_charge = 500;

        if (units < 0) {
            System.out.println("Invalid Value Of Units!");
            return;
        } else {
            energy_charge = units * 12;
        }
        float rebate = 0;
        if (units > 1000) {
            rebate = -(energy_charge * 0.15f);
        }
        electricityBillDisplay("Industrial", units, energy_charge, fixed_charge, rebate);

    }

    private static void commercialConnection(){
        System.out.println("Enter Unit Consumed :");
        int units=scanner.nextInt();
        float energy_charge=0;
        int fixed_charge=150;

        if(units<0){
            System.out.println("Invalid Value Of Units!");
            return;
        } else if (units<=200) {
            energy_charge=units*5;
        } else if (units<=500) {
            energy_charge=(200*5)+((units-200)*7);
        }else{
            energy_charge=(200*5)+(300*7)+((units-500)*10);
        }
        electricityBillDisplay("Commercial",units,energy_charge,fixed_charge,0);
    }

    private static void domesticConnection(){
        System.out.println("Enter Unit Consumed :");
        int units = scanner.nextInt();
        float energy_charge = 0;
        int fixed_charge = 50;

        if (units < 0) {
            System.out.println("Invalid Value Of Units!");
            return;
        } else if (units <= 100) {
            energy_charge = units * 2;
        } else if (units <= 300) {
            energy_charge = (100*2)+((units-100)*3);
        } else {
            energy_charge = (100*2)+(200*3)+((units-300)*5);
        }
        float extra_charge = 0;
        if (energy_charge > 2000) {
            extra_charge = energy_charge * 0.1f;
        }
        electricityBillDisplay("Domestic", units, energy_charge, fixed_charge, extra_charge);
    }

    private static void electricityBillDisplay(String connection_type,int units,float energy_charge,int fixed_charge,float extra_charge){

        System.out.print("Connection Type: "+connection_type+"\n");
        System.out.print("Units: "+units+"\n");
        System.out.print("Energy Charge: "+energy_charge+"\n");
        System.out.print("Fixed Charge: "+fixed_charge +"\n");
        System.out.print("Extra/Rebate "+extra_charge +"\n");
        System.out.print("TOTAL BILL: Rs. "+(energy_charge+fixed_charge+extra_charge) + "\n");

    }

    private static void waterCalculation(String entity){
        System.out.println("Enter number of "+entity+": ");
        int person=scanner.nextInt();

        float total_water_bill=0;

        if(entity.equals("Person")){
            total_water_bill=person*30;
        } else if (entity.equals("Taps")) {
            total_water_bill=person*25;
        }else {
            total_water_bill=person*100;
        }

        if(total_water_bill>3000){
            total_water_bill+=total_water_bill*0.08f;
        }
        System.out.println("Total Water Bill: Rs. "+total_water_bill);
    }

    private static void waterService(){

        while(true){
            System.out.println("---------------WATER SERVICE----------------");
            System.out.println("-> Submenu:");
            System.out.println("1. Residential");
            System.out.println("2. Society");
            System.out.println("3. Factory");
            System.out.println("4. Back");

            System.out.println("Enter your option from Menu:");
            int choice= scanner.nextInt();

            switch (choice){
                case 1:
                    waterCalculation("Person");
                    break;
                case 2:
                    waterCalculation("Taps");
                    break;
                case 3:
                    waterCalculation("Machines");
                    break;
                case 4 :
                    return;
                default:
                    System.out.println("Enter the valid input from 1 to 4");
            }
        }


    }

    private static void internetDisplay(String plan,double price,int duration){
        System.out.println("Internet Bill \n"+plan+"\n Duration: "+duration+" month \n Total: Rs. "+price);
    }

    private static void internetCalculation(String plan){
        System.out.println("Enter your duration (1,3,6) months: ");
        int months= scanner.nextInt();
        switch(months){
            case 1:
                if(plan.equals("Student Plan")){
                    internetDisplay(plan,299,1);
                } else if (plan.equals("Home Plan")) {
                    internetDisplay(plan,499,1);
                }else{
                    internetDisplay(plan,999,1);
                }
                break;
            case 3:
                if(plan.equals("Student Plan")){
                    internetDisplay(plan,799,3);
                } else if (plan.equals("Home Plan")) {
                    internetDisplay(plan,1399,3);
                }else{
                    internetDisplay(plan,2799,3);
                }
                break;
            case 6:
                if(plan.equals("Student Plan")){
                    internetDisplay(plan,(1499 - (1499 * 0.05)),6);
                } else if (plan.equals("Home Plan")) {
                    internetDisplay(plan,(2699 - (2699 * 0.05)),6);
                }else{
                    internetDisplay(plan,(5499 - (5499 * 0.05)),6);
                }
                break;
            default:
                System.out.println("Enter valid value of month from (1,3,6)");

        }
    }

    private static void internetService(){
        while(true){
            System.out.println("---------------INTERNET SERVICE---------------");
            System.out.println("-> Submenu:");
            System.out.println("1. Study Plan");
            System.out.println("2. Home Plan");
            System.out.println("3. Business Plan");
            System.out.println("4. Back");

            System.out.println("Enter your option from Menu:");
            int choice= scanner.nextInt();

            switch (choice){
                case 1:
                    internetCalculation("Student Plan");
                    break;
                case 2:
                    internetCalculation("Home Plan");
                    break;
                case 3:
                    internetCalculation("Business Plan");
                    break;
                case 4 :
                    return;
                default:
                    System.out.println("Enter the valid input from 1 to 4");
            }
        }

    }
}
