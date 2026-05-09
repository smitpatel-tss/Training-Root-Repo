package com.tss.FunctionalInterfaces;

import java.time.LocalDate;
import java.util.Date;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaces {
    public static void main(String[] args) {
        Predicate<Integer> oddCheck=(a)->(a%2==1);

        BiFunction<Integer,Integer,Integer> addition= (Integer a, Integer b) -> Integer.sum(a, b);



        Consumer<Integer> square=FunctionalInterfaces::printMethod ;

        Supplier<LocalDate> getDate= LocalDate::now;

        printDate(getDate);
        printSquare(square);
        additionPrinter(addition);
        printOddCheck(oddCheck);
    }

   static void printMethod(int a){
        System.out.println(a*a);
    }

    static void printDate(Supplier<LocalDate> obj){
        System.out.println(obj.get());
    }

    static void printSquare(Consumer<Integer> obj){
        int a=10;
        obj.accept(10);
    }

    static void additionPrinter(BiFunction<Integer,Integer,Integer> obj){
        int a=10;
        int b=20;
        System.out.println(obj.apply(a,b));
    }

    static void printOddCheck(Predicate<Integer> obj){
        System.out.println(obj.test(10));
    }

}
