package divii;

import java.util.Scanner;

public class demo {
	public static void main(String[] args)
	{
		Scanner ad=new Scanner(System.in);
	    System.out.println("Enter a number");	
		int n=ad.nextInt();
		int fact=1;
		for(int i=1;i<=n;i++)
		{
			fact*=i;
		}
		System.out.println(fact);
}
}

