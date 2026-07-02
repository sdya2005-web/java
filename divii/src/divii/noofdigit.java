package divii;

import java.util.Scanner;

public class noofdigit {
	public static void main(String[] args)
	{
		Scanner ad=new Scanner(System.in);
	    System.out.println("Enter a number");	
		int n=ad.nextInt();
		int count=0;
		while(n!=0)
		{
			int pop=n%10;
			count++;
			n=n/10;
		}
		System.out.println(count);
}
}
