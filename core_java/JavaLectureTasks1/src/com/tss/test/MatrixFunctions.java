package com.tss.test;

import java.util.Arrays;
import java.util.Scanner;

public class MatrixFunctions {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int[][] arr1 = new int[0][];
        int[][] arr2 = new int[0][];

        while (true) {

            System.out.println("\n \n1. Create Matrix");
            System.out.println("2. Display Matrix");
            System.out.println("3. Matrix Sum");
            System.out.println("4. Matrix Multiplication");
            System.out.println("5. Check Magical Matrix");
            System.out.println("6. Check Prime Harmonic");
            System.out.println("7. Exit");
            int choice;

            do {
                System.out.println("Enter Your Choice:");
                choice = scanner.nextInt();
            } while (choice != 1 && choice != 2 && choice != 3 && choice != 4 && choice != 5 && choice != 6 && choice != 7);

            switch (choice) {
                case 1: {
                    System.out.println("\n__________CREATING MATRICES__________");
                    System.out.println("----> Values for Matrix 1 <----");
                    arr1 = createArray();
                    System.out.println("----> Values for Matrix 2 <----");
                    arr2=createArray();
                    break;
                }
                case 2: {
                    System.out.println("\n__________YOUR CREATED MATRICES__________");
                    System.out.println("Matrix 1:");
                    displayArray(arr1);
                    System.out.println("\nMatrix 2");
                    displayArray(arr2);
                    break;
                }
                case 3: {
                    System.out.println("\n__________SUM OF MATRICES__________");

                    if (arr1.length == 0 && arr2.length == 0) {
                        System.out.println("First Enter two matrices!");
                        System.out.println("----> Values for Matrix 1 <----");
                        arr1 = createArray();
                        System.out.println("----> Values for Matrix 2 <----");
                        arr2 = createArray();
                    }else if (arr2.length==0) {
                        System.out.println("Enter second matrix:");
                        System.out.println("----> Values for Matrix 2 <----");
                        arr2 = createArray();
                    }

                    int[][] sum = matrixSUm(arr1, arr2);
                    if (sum == null) {
                        System.out.println("Enter Matrix with same size!!");
                    } else {
                        System.out.println("Sum of your matrices:");
                        displayArray(sum);
                    }
                    break;
                }
                case 4: {
                    System.out.println("\n__________MULTIPLICATION OF MATRICES__________");

                    if (arr1.length == 0 && arr2.length == 0) {
                        System.out.println("First Enter two matrices!");
                        System.out.println("----> Values for Matrix 1 <----");
                        arr1 = createArray();
                        System.out.println("----> Values for Matrix 2 <----");
                        arr2 = createArray();
                    } else if (arr2.length==0) {
                        System.out.println("Enter second matrix:");
                        System.out.println("----> Values for Matrix 2 <----");
                        arr2 = createArray();
                    }

                    int[][] ans = matrixMul(arr1, arr2);
                    if (ans == null) {
                        System.out.println("Matrix dimensions are not Valid...!");
                    } else {
                        System.out.println("Multiplication of your matrices is:");
                        displayArray(ans);
                    }
                    break;

                }
                case 5: {
                    System.out.println("\n__________CHECKING FOR MAGICAL MATRIX__________");

                    if (arr1.length == 0 && arr2.length == 0){
                        System.out.println("Enter Your Matrix details:");
                        arr1=createArray();
                        isMagicalMatrixPrint(arr1);
                    }
                    else if (arr1.length!=0 && arr2.length!=0) {
                        int matrixNum;
                        do {
                            System.out.println("Which matrix you want to check?(1 or 2):");
                            matrixNum = scanner.nextInt();

                        } while (matrixNum != 1 && matrixNum != 2);

                        switch (matrixNum) {
                            case 1: {
                                isMagicalMatrixPrint(arr1);
                                break;
                            }
                            case 2: {
                                isMagicalMatrixPrint(arr2);
                                break;
                            }
                        }

                    }
                    else if (arr1.length!=0) {
                        isMagicalMatrixPrint(arr1);
                    }else {
                        isMagicalMatrixPrint(arr2);
                    }

                }
                break;


                case 6: {
                    System.out.println("__________CHECKING FOR PRIME HARMONIC__________");

                    if (arr1.length == 0 && arr2.length == 0){
                        System.out.println("Enter Your Matrix details:");
                        arr1=createArray();
                        isPrimeHarmonicPrint(arr1);
                    }
                    else if (arr1.length!=0 && arr2.length!=0) {
                        int matrixNum;
                        do {
                            System.out.println("Which matrix you want to check?(1 or 2):");
                            matrixNum = scanner.nextInt();

                        } while (matrixNum != 1 && matrixNum != 2);

                        switch (matrixNum) {
                            case 1: {
                                isPrimeHarmonicPrint(arr1);
                                break;
                            }
                            case 2: {
                                isPrimeHarmonicPrint(arr2);
                            }
                        }

                    }
                    else if (arr1.length!=0) {
                        isPrimeHarmonicPrint(arr1);
                    }else{
                        isPrimeHarmonicPrint(arr2);
                    }
                    break;
                }
                case 7: {
                    System.out.println("-------EXIT-------");
                    return;
                }
                default:
                    System.out.println("Enter Valid number from 1-7...");
            }
        }
    }


public static int[][] createArray() {
    System.out.println("Enter size you need for matrix (m and n for m x n size):");
    int m = scanner.nextInt();
    int n = scanner.nextInt();

    int arr[][] = new int[m][n];
    System.out.print("Enter values of your array, row vise:\n");
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            arr[i][j] = scanner.nextInt();
        }
    }

    return arr;
}

public static void displayArray(int[][] arr) {
    for (int i = 0; i < arr.length; i++) {
        System.out.println(Arrays.toString(arr[i]));
    }
}

public static int[][] matrixSUm(int[][] arr1, int[][] arr2) {
    if (arr1.length != arr2.length) {
        return null;
    }
    int [][]ans = new int[arr1.length][arr1[0].length];
    for (int i = 0; i < arr1.length; i++) {
        if (arr1[i].length != arr2[i].length) {
            System.out.println("Enter Matrix with same size!!");
            return null;
        }
        for (int j = 0; j < arr1[i].length; j++) {

            ans[i][j] = arr1[i][j] + arr2[i][j];
        }
    }
    return ans;
}

public static int[][] matrixMul(int[][] arr1, int[][] arr2) {
    if (arr1[0].length != arr2.length) {
        return null;
    }

    int[][] ans = new int[arr1.length][arr2[0].length];


    for (int i = 0; i < arr1.length; i++) {

        for (int j = 0; j < arr2[0].length; j++) {
            int sum = 0;
            for (int k = 0; k < arr1[0].length; k++) {
                sum += (arr1[i][k] * arr2[k][j]);
            }
            ans[i][j] = sum;
        }
    }

    return ans;

}
private static void isMagicalMatrixPrint(int[][]arr){
    if (isMagicalMatrix(arr)) {
        System.out.println("YESSS! Your matrix is Magical Matrix :)");
    } else {
        System.out.println("NOOO! Your matrix is Magic Less :(");
    }
}
public static boolean isMagicalMatrix(int[][] arr) {
    if (arr.length==0 || arr.length != arr[0].length) {
        return false;
    }
    int currentSum = 0;
    int totalSum = 0;

    int diag1Sum = 0;
    int diag2Sum = 0;

    for (int i = 0; i < arr.length; i++) {
        totalSum += arr[0][i];
    }

    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr.length; j++) {
            currentSum += arr[i][j];

            if (i == j) {
                diag1Sum += arr[i][j];
            }
            if (i + j == arr.length - 1) {
                diag2Sum += arr[i][j];
            }
        }
        if (currentSum != totalSum) {
            return false;
        }
        currentSum = 0;
    }

    if (diag1Sum != totalSum || diag2Sum != totalSum) {
        return false;
    }
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr.length; j++) {
            currentSum += arr[j][i];
        }
        if (currentSum != totalSum) {
            return false;
        }
        currentSum = 0;
    }
    return true;
}

public static boolean isPrime(int n) {
    if (n <= 1) {
        return false;
    }

    for (int i = 2; i <= n / 2; i++) {
        if (n % i == 0) {
            return false;
        }
    }
    return true;
}

private static void isPrimeHarmonicPrint(int[][] arr){
    if (isPrimeHarmonic(arr)) {
        System.out.println("YESSS! It's a Prime Harmonic");
    } else {
        System.out.println("NOPE! It's not a Prime Harmonic");
    }
}

private static boolean isPrimeHarmonic(int[][] arr) {
    if (arr.length==0 || arr[0].length < 3) {
        return false;
    }
    int count = 0;
    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr[i].length; j++) {
            if (isPrime(arr[i][j])) {
                count++;
            }
        }
        if (count != 3) {
            return false;
        }
        count = 0;
    }
    return true;
}
}
