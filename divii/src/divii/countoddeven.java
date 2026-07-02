package divii;
import java.util.Scanner;
public class countoddeven {
	public static void main(String[] args)
	{
		Scanner ad=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=ad.nextInt();
		int even=0,odd=0;
		while(a>0)
		{
			int num=a%10;
			if(num%2==0)
		      even++;
			else
				odd++;
			a=a/10;
		}
		System.out.println("even digits= "+even);
		System.out.println("odd digits= "+odd);


}
}
