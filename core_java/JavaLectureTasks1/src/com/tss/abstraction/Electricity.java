package com.tss.abstraction;

public class Electricity extends Resource{
    Electricity(long resourceId, String departmentName,double baseRate, double usage){
        super(resourceId,departmentName,baseRate,usage);
    }

    void resourceRegistration(){}
    void usageEntry(){}
     void billGeneration(){}
    double costCalculation(){
        return 0;
    }



}
