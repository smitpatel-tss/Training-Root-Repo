package com.tss.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MainOrder {
    public static void main(String[] args) {
        List<Order> orderList = new ArrayList<>();
        orderList.add(new Order(1, "Jayesh", "Clothing", 9, 500, "Shipped"));
        orderList.add(new Order(2, "Jayesh", "Electronic", 6, 1000, "Delivered"));
        orderList.add(new Order(3, "Dave", "Electronic", 11, 200, "Pending"));
        orderList.add(new Order(4, "Jayesh", "Electronic", 3, 1500, "Shipped"));
        orderList.add(new Order(5, "Jayesh", "Clothing", 5, 700, "Delivered"));
        orderList.add(new Order(6, "Dave", "Clothing", 8, 400, "Shipped"));
        orderList.add(new Order(7, "Swabhav TechLabs", "Food", 2, 2500, "Delivered"));
        orderList.add(new Order(8, "Swabhav TechLabs", "Furniture", 1, 12000, "Shipped"));
        orderList.add(new Order(9, "Trump", "Clothing", 12, 550, "Shipped"));
        orderList.add(new Order(10, "Tannu", "Food", 10, 900, "Delivered"));

        System.out.println("\n==============================");
        System.out.println("1. Orders where Customer Name is Jayesh");
        System.out.println("==============================");

        orderList.stream()
                .filter(order -> order.getCustomerName().equals("Jayesh"))
                .forEach(System.out::println);


        System.out.println("\n==============================");
        System.out.println("2. Orders with Status Delivered");
        System.out.println("==============================");

        orderList.stream()
                .filter(order -> order.getStatus().equals("Delivered"))
                .forEach(System.out::println);


        System.out.println("\n==============================");
        System.out.println("3. Distinct Product Categories");
        System.out.println("==============================");

        orderList.stream()
                .map(Order::getProductCategory)
                .distinct()
                .forEach(System.out::println);


        System.out.println("\n==============================");
        System.out.println("4. Total Amount of Shipped Orders");
        System.out.println("==============================");

        System.out.println(
                orderList.stream()
                        .filter(order -> order.getStatus().equals("Shipped"))
                        .map(order -> order.getQuantity() * order.getPricePerUnit())
                        .reduce(0.0, Double::sum)
        );


        System.out.println("\n==============================");
        System.out.println("5. Average Quantity of Electronic Items");
        System.out.println("==============================");

        int totalQuantity = orderList.stream()
                .filter(order -> order.getProductCategory().equals("Electronic"))
                .map(Order::getQuantity)
                .reduce(0, Integer::sum);

        long numberOfOrder = orderList.stream()
                .filter(order -> order.getProductCategory().equals("Electronic"))
                .count();

        System.out.println("Average Electronic items Quantity: "
                + (double) totalQuantity / numberOfOrder);


        System.out.println("\n==============================");
        System.out.println("6. Order with Maximum Total Value");
        System.out.println("==============================");

        System.out.println(
                orderList.stream()
                        .max((q1, q2) -> (int) (
                                (q1.getQuantity() * q1.getPricePerUnit()) - (q2.getQuantity() * q2.getPricePerUnit())
                        ))
                        .get()
        );


        System.out.println("\n==============================");
        System.out.println("7. Group By Status (Count)");
        System.out.println("==============================");

        orderList.stream()
                .collect(Collectors.groupingBy(Order::getStatus, Collectors.counting()))
                .forEach((status, count) -> System.out.println(status + " : " + count));


        System.out.println("\n==============================");
        System.out.println("8. Customer With More than 2 Orders");
        System.out.println("==============================");

        orderList.stream()
                .collect(Collectors.groupingBy(Order::getCustomerName, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(stringLongEntry -> stringLongEntry.getValue() > 2)
                .forEach((set) -> System.out.println(set.getKey() + " : " + set.getValue()));


        System.out.println("\n==============================");
        System.out.println("9. Top 3 Orders by Total Value (Descending)");
        System.out.println("==============================");

        orderList.stream()
                .sorted((o1, o2) -> (int) (
                        (o2.getQuantity() * o2.getPricePerUnit()) - (o1.getQuantity() * o1.getPricePerUnit())
                ))
                .limit(3)
                .forEach(System.out::println);


        System.out.println("\n==============================");
        System.out.println("10. Check for - All orders in Clothing have quantity less than 10");
        System.out.println("==============================");

        System.out.println(orderList.stream()
                .filter(order -> order.getProductCategory().equals("Clothing"))
                .allMatch(order -> order.getQuantity() < 10)
        );

    }
}
