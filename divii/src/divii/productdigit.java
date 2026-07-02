package divii;

import java.util.Scanner;

public class productdigit {
	public static void main(String[] args)
	{
		Scanner ad=new Scanner(System.in);
	    System.out.println("Enter a number");	
		int n=ad.nextInt();
		int product=1;
		while(n>0)
		{
			int digit=n%10;
			product=product*digit;
			n=n/10;
		}
		System.out.println(product);
	}
}

