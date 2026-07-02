package day6;
import java.util.Scanner;
public class searchstring {
 public static void main(String[] args)
 {
	 String name="hello world";
	 char key='o';
	 char[] arr=name.toCharArray();
	 System.out.println(search(arr,key));
	 
	 
	 
 }
 static int search(char[] arr,char key)
 {
	 for(int i=0;i<arr.length;i++) {
		 if(key==arr[i])
		 {
			 return i;
		 }
	 }
	 return -1;
 }
}
