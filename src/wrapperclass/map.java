package wrapperclass;

import java.util.Iterator;
import java.util.LinkedList;

public class map {
public static void main(String[] args) {
	LinkedList<Integer> li= new LinkedList<>();
	for(int i=0;i<10;i++) {
		li.add(i);
	}
	System.out.print(li);
	 Iterator<Integer> j=li.iterator();
	while(j.hasNext()) {
		System.out.println(j.next());
	}
	for(Integer i:li) System.out.println(i);
}
}
