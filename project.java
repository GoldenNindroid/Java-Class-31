package codingal.SecondSetOfClasses.classThirtyOne;

import java.util.Scanner;

public class project {
    ///Write a program to showcase your understanding of SELECTION SORT. 
    // You have been given an A array consisting of N integers. 
    // All the elements in this array are guaranteed to be unique. 
    // For each position i in the array A you need to find the position 
    // A[i] should be present in, if the array was a sorted array. 
    // You need to find this for each i and print the resulting solution.
    static void sort(int arr[]){
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min_idx]){
                    min_idx = j;
                    
                }
            }
            int temp = arr[min_idx];
            arr[min_idx] = arr[i];
            arr[i] = temp;
            System.out.println("Index " + min_idx + "was swapped with Index " + i);
        }
    }
    static void printArray(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number of elemnts: ");
        int n = scn.nextInt();
        int arr[] = new int[n];
        
        System.out.println("Enter the elements: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = scn.nextInt();
        }
        System.out.println("Unsorted Array: ");
        printArray(arr);
        sort(arr);
        System.out.println("Sorted Array: ");
        printArray(arr);
        
        scn.close();
    }
}
