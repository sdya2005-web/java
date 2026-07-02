package day6;
import java.util.Scanner;
public class linearsearch {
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
		int b=search(arr,key);
		if(b==1) {
			System.out.println("found");
		}
		else
		{
			System.out.println(" not found");
		}
	}
	static int search(int[] arr,int key) {
		Scanner sc=new Scanner(System.in);
		
		for(int num:arr) {
			if(num==key) {
				return 1;
				
			}
		}
		return -1;
		
		}
		
	}

