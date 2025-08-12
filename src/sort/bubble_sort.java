package sort;
import java.util.*;
public class bubble_sort {
	public static void main(String[] args) {
	int flag=0,temp;
     int[] arr= {1,4,2,7,9,4};
     for(int i=0;i<arr.length-1;i++) {
    	 for(int j=1;j<arr.length-flag;j++) {
    		 if(arr[i]<arr[j]) {
    			 temp=arr[j];
    			 arr[j]=arr[j+1];
    			 arr[j+1]=temp;
    			 flag++;
    		 }
    	 }
     }
     for(int i=0;i<arr.length;i++) {
     System.out.print(arr[i]);
     }
}}
