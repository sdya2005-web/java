package day6;
import java.util.Scanner;
public class linearsearchnonfun {
	
	
		public static void main(String[] args) { 
			Scanner sc=new Scanner(System.in);
			System.out.println("enter size");
			int a=sc.nextInt();
			int[] arr=new int[a];
			System.out.println("enter numbers");
			for(int i=0;i<arr.length;i++) {
				arr[i]=sc.nextInt();
			}
			System.out.println("enter target");
			int key=sc.nextInt();
			int index=-1;
			for(int num:arr) {
				if(num==key) {
					index=num;
				}
			}
			if(index==-1) {
				System.out.println("not fount");
			}
			else
			{
				System.out.println(" fount");
			}
}
}