package day6;

public class searchrange {
	public static void main(String[] args)
	 {
		 
		 int[] arr=new int[] {10,20,30,40,50,60,70};
		 int start=2;
		 int end=5;
		 int key=70;
		 int index=-1;
		 for(int i=start;i<=end;i++) {
			 if(key==arr[i]) {
				 index=i;
				 System.out.println(i);
			 }
		 }
		 if(index==-1) {
		 System.out.println("not found");
	 }
		 else
		 {
			 System.out.println(" found");
		 }
}
}