package com.tss.streams;

import java.util.*;
import java.util.function.Predicate;

public class TestStream {
    public static void main(String[] args) {
//        List<Integer> lst=Arrays.asList(10,21,30,41,50);
//
//        lst.stream().forEach(System.out::println);
//        System.out.println("-----");
//
//        Predicate<Integer> condition=number->number%2==1;
//
//        lst.stream().map((number)->number%2==0?number:number*number).forEach(System.out::println);
//
//        System.out.println("------");
//        lst.stream().map(number->{
//            if(condition.test(number)){
//                return number*number;
//            }
//            return number;
//        }).forEach(System.out::println);
//        System.out.println("------");
//
//
//        lst.stream().sorted((number,number1)->number1-number).forEach(System.out::println);

        String[]names={"Jayesh","Nimesh","Mark","Mahesh","Ramesh"};


        System.out.println(Arrays.toString(Arrays.stream(names).limit(3).sorted().toArray()));

        Arrays.stream(names).limit(3).sorted().filter(name->name.contains("a")).forEach(System.out::println);

        System.out.println(Arrays.toString(Arrays.stream(names).sorted((name1,name2)->name2.compareTo(name1)).toArray()));

        Arrays.stream(names).forEach(name-> System.out.println(name.substring(0,3)));

        System.out.println("-----");

        Arrays.stream(names).map(name->name.length()<=4?name:"").forEach(System.out::println);







    }
}
