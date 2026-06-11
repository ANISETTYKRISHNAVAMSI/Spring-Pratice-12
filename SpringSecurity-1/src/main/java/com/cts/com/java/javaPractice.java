package com.cts.com.java;

import java.util.Arrays;
import java.util.Scanner;

public class javaPractice {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 int rowsize =sc.nextInt();
		 int arr [][]= new int [rowsize][];
		 System.out.println("no .of rows");
		 for (int i=0; i<rowsize;i++ ) {
			 System.out.println("Enter number of columns for row " + i+ ":");
			 int colsize= sc.nextInt();
			 arr[i] = new int [colsize];
			 System.out.println("Enter " + colsize + " values for row " + i + ":");
			 for (int j=0; j<colsize;j++) {
				 arr[i][j]=sc.nextInt();
			 }
		 }
		 
		 for (int i=0;i<arr.length;i++) {
			 System.out.println(Arrays.toString(arr[i]));
		 }
		 int sum=0;
		 for(int i=0; i<arr.length;i++) {
			 for (int j=0; j<arr[i].length;j++) {
				 sum+=arr[i][j];
			 }
		 }
		 System.out.println(sum);

	}

}
