package searching;
import java.util.*;
public class binary_search {
	public static int binary (int[] arr,int target) {
		int low=0,high=arr.length-1;
		Arrays.sort(arr);
		while(low<=high) {
			int mid=(high-low)/2;
			if(arr[mid]==target)return mid;
			else if(arr[mid]<target) low++;
			else high=mid+1;
		}
		return -1;
	}
	public static void main(String[] args) {
		Scanner sc=new  Scanner(System.in);
		System.out.print("Enetr size:");
		int size=sc.nextInt();
		System.out.print("Enter traget:");
		int target=sc.nextInt();
		int[] arr = new int[size];
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		Arrays.sort(arr);;
		int index=binary(arr,target);   
	

	 if(index!=-1) {

		 System.out.println("index=="+index);

	 }

	 else {

		 System.out.println("element not found");

	 }}
}
