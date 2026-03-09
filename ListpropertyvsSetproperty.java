package javaProgramsPractice;

import java.util.ArrayList;
import java.util.List;

public class ListpropertyvsSetproperty {

	public static void main(String[] args) {
		System.out.println("Upcasting elements");
	      List l1=new ArrayList();
	      l1.add("sita");
	      l1.add(11);
	      l1.add("mamata");
	      l1.add("syam");
	      System.out.println(l1.isEmpty());
	      System.out.println(l1.get(3));
	      System.out.println(l1.remove(0));
	      System.out.println(l1);
	      
	}
}
