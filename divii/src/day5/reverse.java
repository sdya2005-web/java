package day5;

import java.util.Scanner;

public class reverse {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size");
		int a=sc.nextInt();
		int[] arr=new int[a];
		System.out.println("enter numbers");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=a-1;i>=0;i--) {
			System.out.println(arr[i]);
		}
}
}


