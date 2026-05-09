package com.tss.test;

import java.util.Arrays;

public class ArrayPractice1 {
    public static void main(String[] args) {

        int [] arr={2,3,4,5,0,0};
//        System.out.println(maxArray(arr));
//        System.out.println(secondMaxArray(arr));
//        System.out.println(Arrays.toString(rotateArray(arr,2)));
//        System.out.println(peakElementArray(arr));

//        System.out.println(Arrays.toString(squareSortedArray(arr)));

        System.out.println(Arrays.toString(prodOfElements(arr)));
    }
    static int maxArray(int [] arr){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }

    static int secondMaxArray(int [] arr){
        int secMax=Integer.MIN_VALUE;
        int max=secMax;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                secMax=max;
                max=arr[i];
            }
            else if( secMax<arr[i]){
                secMax=arr[i];
            }
        }
        return secMax;

    }

    static int [] rotateArray(int [] arr, int p){
        int n= arr.length;
        p=p%n;
        int [] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[(i+p)%n]=arr[i];
        }

        return ans;
    }

    static int peakElementArray(int [] arr){
        if(arr.length==1){
            return arr[0];
        }
        if(arr.length<3){
            return Math.max(arr[0],arr[1]);

        }
        for(int i=0;i<arr.length-2;i++){
            if(arr[i+1]>=arr[i] && arr[i+2]<=arr[i+1]){
                return arr[i+1];
            }
        }
        return Math.max(arr[0],arr[arr.length-1]);
    }

    static int [] squareSortedArray(int [] arr){
        for(int i=0;i<arr.length;i++){
            arr[i]=arr[i]*arr[i];
        }
        int [] ans=new int[arr.length];
        int left=0;
        int right=arr.length-1;
        int i=right;

        while(left<=right){

            if(arr[left]<arr[right]){
                ans[i]=arr[right];
                i--;
                right--;
            }else{
                ans[i]=arr[left];
                left++;
                i--;
            }
        }
        return ans;
    }

    static int[] prodOfElements(int [] arr){
        int n=arr.length;
        int [] prod=new int[n];
        int prodOfArr=1;
        int zeroCount=0;

        for(int i=0;i<n;i++){
            if(arr[i] !=0){
                prodOfArr*=arr[i];
            }else{
                zeroCount++;
            }
        }

        if(zeroCount>=2){
            return prod;
        }else if(zeroCount==1){
            for(int i=0;i<n;i++){
                if(arr[i]==0){
                    prod[i]=prodOfArr;
                }
            }
        }else{
            for(int i=0;i<n;i++){
                prod[i]=prodOfArr/arr[i];
            }
        }
       return prod;

    }
}
