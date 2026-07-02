package day4;

import java.util.Scanner;

public class alphabettable {
	public static void main(String[] args)
	 {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the character");
		char n=sc.next().charAt(0);
		 for(char i='A';i<=n;i++) {
			 for(char j='A';j<=i;j++) {
				 System.out.print(j+ " ");
			 }
			System.out.println(); 
		 }
}
}