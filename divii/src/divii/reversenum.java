package divii;

import java.util.Scanner;

public class reversenum {
	public static void main(String[] args)
	{
		Scanner ad=new Scanner(System.in);
	    System.out.println("Enter a number");	
		int n=ad.nextInt();
		int rev=0;
		while(n!=0)
		{
			int pop=n%10;
			n=n/10;
			rev=rev*10+pop;
		}
		System.out.println(rev);
}
}
