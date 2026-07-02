package day4;

import java.util.Scanner;

public class zigzagnumber {
	public static void main(String[] args)
	 {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number");
	int n=sc.nextInt();
	for(int i=1;i<=n;i++) {
		if(i%2!=0) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			
		}
		else
		{
			for(int j=i;j>=1;j--) {
				System.out.print(j+" ");
			}
		}
		System.out.println();
	}
}
}
