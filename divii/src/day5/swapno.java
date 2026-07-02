package day5;

import java.util.Scanner;

public class swapno {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size");
		int a=sc.nextInt();
		int[] arr=new int[a];
		System.out.println("enter numbers");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<a;i++) {
			{
				for(int j=a-1;j>=0;j--) {
					int temp=arr[i];
					arr[i]=arr[a-1-i];
					arr[a-1-i]=temp;
					
				}
			}
			System.out.println(arr[i]);
		}
}
}
