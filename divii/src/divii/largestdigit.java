package divii;
import java.util.Scanner;
public class largestdigit {
	public static void main(String[] args)
	{
		Scanner ad=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=ad.nextInt();
		int large=0;
		while(a>0)
		{
			int num=a%10;
			if(num>large)
			{
				large=num;
		     }
		a=a/10;
		}
	System.out.println("largest digit = "+large);
	
}
}
