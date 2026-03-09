package javaProgramsPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;

public class Iterator_pgm {

	public static void main(String[] args) {
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("Sai");
		a1.add("Amani");
		
	a1.add("Deepu");
	a1.add("sita");
	System.out.println("Array is:"+a1);
	Collections.sort(a1);
	System.out.println(a1);
	String a2=a1.get(2);
	System.out.println("Array is:"+a2);
	System.out.println("Iteration using Iterator");
	Iterator <String> a3=a1.iterator();
	
	while(a3.hasNext()) {
	System.out.println(a3.next());
	}
	System.out.println("Iteration using ListIterator");
	
	ListIterator <String> a4=a1.listIterator();
	while(a4.hasNext())
	{
		System.out.println(a4.next());
			
	}
	System.out.println("BackwardIteration using Iterator");
	
	while(a4.hasPrevious())
	{
		System.out.println(a4.previous());
		
	}
	}

}
