package divii;
import java.util.Scanner;
public class countzero {
	public static void main(String[] args)
	{
		Scanner ad=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=ad.nextInt();
		boolean number=false;
		while(a>0)
		{
			int b=a%10;
		if(b==0)
		{
				number = true;
				
		}
				a=a/10;	
		}
		if(number)
		{
			System.out.println("given number contain zero");
		}
		else
		{
		System.out.println("given number not contain zero");
		}
		
	}
}


