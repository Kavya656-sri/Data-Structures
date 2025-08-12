package sort;
import java.util.*;
public class selection_sort {
	public static void selection(int[] arr) {
		int minIndex;
			for(int i=0;i<arr.length-1;i++) {
				minIndex=i;
				for(int j=i+1;j<arr.length;j++) {
					if(arr[j]<arr[minIndex]) {
						minIndex=j;
					}
				}
				int temp=arr[minIndex];
			}
		}
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
					System.out.println("Enter the size:");
		
					int size = s.nextInt();
		
					int[] arr = new int[size];
		
					for (int i = 0; i < size; i++) {
		
						arr[i] = s.nextInt();
		
		
		
					}
		
					selection(arr);
		
					for (int i : arr)
		
						System.out.println(i);
		
	}

}
//
