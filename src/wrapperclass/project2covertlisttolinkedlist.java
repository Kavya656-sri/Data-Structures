package wrapperclass;
import java.util.*;
public class project2covertlisttolinkedlist {
	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5};
		LinkedList<Integer> li=new LinkedList<Integer>();
		for(int i:arr) {
			li.add(i);
		}
		int l=0;
		int[] brr=new int[li.size()];
		for(Integer k:li) {
			brr[l]=li.get(l);
			l++;
		}
		System.out.println();
	}
}
