package com.tss.multiThreading;

import java.util.concurrent.*;

public class ExecutorServicePractice {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService threadService= Executors.newFixedThreadPool(2);

        Callable<String> task1=()->{
            for(int i=1;i<=10;i++){
                System.out.println("Task1 printing: "+i);
            }
            return "Task1 COMPLETED!";
        };
        Callable<String> task2=()->{
            for(int i=1;i<=10;i++){
                System.out.println("Task1 printing: "+i);
            }
            return "Task2 COMPLETED!";
        };

        Future<String> f1=threadService.submit(task1);
        System.out.println("Task1 state: "+f1.isDone());
        System.out.println(f1.get());

        Future<String> f2=threadService.submit(task2);
        System.out.println(f2.get());
        System.out.println("Task2 state: "+f2.isDone());




        threadService.shutdown();
    }
}
